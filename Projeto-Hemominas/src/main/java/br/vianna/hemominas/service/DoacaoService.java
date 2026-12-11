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

    public void concluirDoacao(int doacaoId, br.vianna.hemominas.model.user.Funcionario funcionario, String identificadorBolsa) throws SQLException {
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

                if (funcionario == null) {
                    throw new SQLException("Funcionário responsável não encontrado.");
                }

                if (identificadorBolsa == null || identificadorBolsa.trim().isEmpty()) {
                    throw new SQLException("Informe o identificador da bolsa.");
                }

                doacao.setFuncionario(funcionario);
                doacao.setIdentificadorBolsa(identificadorBolsa.trim());
                doacao.setStatus(StatusDoacao.CONCLUIDA);
                doacao.setDataEfetiva(LocalDateTime.now());

                doacaoDAO.atualizar(doacao, conn);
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
    public void cancelarDoacao(int doacaoId) throws SQLException {
        Doacao doacao = doacaoDAO.buscarPorId(doacaoId);

        if (doacao == null) {
            throw new SQLException("Doação não encontrada.");
        }

        StatusDoacao status = doacao.getStatus();

        if (status != StatusDoacao.AGENDADA
                && status != StatusDoacao.TRIADA_APTA) {
            throw new SQLException(
                "Somente doações AGENDADAS ou TRIADAS_APTAS podem ser canceladas."
            );
        }

        doacaoDAO.cancelar(doacaoId);
    }
}
