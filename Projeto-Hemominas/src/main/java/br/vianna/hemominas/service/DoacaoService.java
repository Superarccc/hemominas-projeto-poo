package br.vianna.hemominas.service;

import br.vianna.hemominas.dao.impl.DoacaoDAO;
import br.vianna.hemominas.model.Doacao;
import br.vianna.hemominas.model.domain.StatusDoacao;
import br.vianna.hemominas.util.ConnectionFactory;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDateTime;

@FunctionalInterface
interface ConnectionProvider {
    Connection obterConexao() throws SQLException;
}

public class DoacaoService {
    private final DoacaoDAO doacaoDAO;
    private final ConquistasService conquistasService;
    private final ConnectionProvider connectionProvider;

    public DoacaoService() {
        this(ConnectionFactory::obterConexao);
    }

    public DoacaoService(ConnectionProvider provider) {
        this.doacaoDAO = new DoacaoDAO();
        this.conquistasService = new ConquistasService();
        this.connectionProvider = provider;
    }

    public void concluirDoacao(int doacaoId) throws SQLException {
        Connection conn = null;
        SQLException exceptionOriginal = null;

        try {
            conn = connectionProvider.obterConexao();

            conn.setAutoCommit(false);

            try {
                Doacao doacao = doacaoDAO.buscarPorIdComBloqueio(doacaoId, conn);

                if (doacao == null) {
                    throw new SQLException("Doação com ID " + doacaoId + " não encontrada");
                }

                StatusDoacao statusAnterior = doacao.getStatus();
                
                if (statusAnterior == StatusDoacao.CONCLUIDA) {
                    conn.rollback();
                    return;
                }
                
                if (statusAnterior != StatusDoacao.TRIADA_APTA) {
                    throw new SQLException(
                        "Doação com ID " + doacaoId + " possui status '" + statusAnterior + 
                        "' e não pode ser concluída. Apenas doações com status TRIADA_APTA podem ser concluídas."
                    );
                }

                if (doacao.getFuncionario() == null) {
                    throw new SQLException(
                        "Doação com ID " + doacaoId + 
                        " não possui responsável (funcionário) atribuído. Impossível concluir."
                    );
                }

                if (doacao.getIdentificadorBolsa() == null || 
                    doacao.getIdentificadorBolsa().trim().isEmpty()) {
                    throw new SQLException(
                        "Doação com ID " + doacaoId + 
                        " não possui identificador único da bolsa. Impossível concluir."
                    );
                }

                LocalDateTime agora = LocalDateTime.now();
                doacaoDAO.atualizarStatusEData(doacaoId, StatusDoacao.CONCLUIDA, agora, conn);

                conquistasService.processarDesbloqueios(doacao.getDoador().getId(), conn);

                conn.commit();

            } catch (SQLException e) {
                exceptionOriginal = e;
                try {
                    conn.rollback();
                } catch (SQLException rollbackEx) {
                    e.addSuppressed(rollbackEx);
                }
                throw e;
            }

        } catch (SQLException e) {
            exceptionOriginal = e;
            throw new SQLException(
                "Erro ao concluir doação ID " + doacaoId + ": " + e.getMessage(), e
            );

        } finally {
            if (conn != null) {
                SQLException exceptionNoFinally = null;
                
                try {
                    if (!conn.isClosed()) {
                        conn.setAutoCommit(true);
                    }
                } catch (SQLException autoCommitEx) {
                    exceptionNoFinally = autoCommitEx;
                }
                
                try {
                    if (!conn.isClosed()) {
                        conn.close();
                    }
                } catch (SQLException closeEx) {
                    if (exceptionNoFinally != null) {
                        closeEx.addSuppressed(exceptionNoFinally);
                    }
                    exceptionNoFinally = closeEx;
                }
                
                if (exceptionNoFinally != null) {
                    if (exceptionOriginal != null) {
                        exceptionOriginal.addSuppressed(exceptionNoFinally);
                    } else {
                        throw new SQLException(
                            "Erro ao fechar conexão após conclusão da doação ID " + doacaoId + 
                            ": " + exceptionNoFinally.getMessage(), exceptionNoFinally
                        );
                    }
                }
            }
        }
    }
}
