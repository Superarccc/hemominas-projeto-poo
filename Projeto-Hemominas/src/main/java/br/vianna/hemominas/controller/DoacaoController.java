package br.vianna.hemominas.controller;

import br.vianna.hemominas.dao.impl.DoacaoDAO;
import br.vianna.hemominas.model.Doacao;
import br.vianna.hemominas.model.domain.StatusDoacao;
import br.vianna.hemominas.model.domain.TipoPerfil;
import br.vianna.hemominas.service.DoacaoService;
import br.vianna.hemominas.service.SessionContext;
import br.vianna.hemominas.dao.impl.FuncionarioDAO;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class DoacaoController {
    private DoacaoService doacaoService;
    private DoacaoDAO doacaoDAO;
    private FuncionarioDAO funcionarioDAO = new FuncionarioDAO();

    public DoacaoController() {
        this.doacaoService = new DoacaoService();
        this.doacaoDAO = new DoacaoDAO();
    }

    public List<Doacao> listarParaTriagem() {
        if (SessionContext.getInstance().getTipoPerfil() != TipoPerfil.FUNCIONARIO) {
            throw new RuntimeException("Acesso restrito a funcionários.");
        }

        try {
            List<Doacao> doacoes = doacaoDAO.listar();
            List<Doacao> emTriagem = new ArrayList<>();
            for (Doacao d : doacoes) {
                if (d.getStatus() == StatusDoacao.AGENDADA) {
                    emTriagem.add(d);
                }
            }
            return emTriagem;
        } catch (SQLException e) {
            System.err.println("Erro ao listar doações para triagem: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public boolean marcarTriagem(int doacaoId, StatusDoacao novoStatus) {
        if (SessionContext.getInstance().getTipoPerfil() != TipoPerfil.FUNCIONARIO) {
            throw new RuntimeException("Acesso restrito a funcionários.");
        }

        try {
            Doacao doacao = doacaoDAO.buscarPorId(doacaoId);
            if (doacao == null) {
                System.err.println("Doação não encontrada.");
                return false;
            }

            doacao.setStatus(novoStatus);
            doacaoDAO.atualizar(doacao);
            return true;
        } catch (SQLException e) {
            System.err.println("Erro ao marcar triagem: " + e.getMessage());
            return false;
        }
    }

    public String concluirDoacao(int doacaoId, String identificadorBolsa) {
        if (SessionContext.getInstance().getTipoPerfil() != TipoPerfil.FUNCIONARIO) {
            throw new RuntimeException("Acesso restrito a funcionários.");
        }

        try {
            Doacao doacao = doacaoDAO.buscarPorId(doacaoId);
            if (doacao == null) {
                return "Erro: Doação não encontrada.";
            }

            int funcionarioId = SessionContext.getInstance().getPessoaId();

            br.vianna.hemominas.model.user.Funcionario funcionario =
                    funcionarioDAO.buscarPorId(funcionarioId);

            doacaoService.concluirDoacao(doacaoId, funcionario, identificadorBolsa);

            return "Doação concluída com sucesso! Conquistas verificadas.";

        } catch (Exception e) {
            return "Erro ao concluir doação: " + e.getMessage();
        }
    }
    public String cancelarDoacao(int doacaoId) {
        if (SessionContext.getInstance().getTipoPerfil() != TipoPerfil.FUNCIONARIO) {
            throw new RuntimeException("Acesso restrito a funcionários.");
        }

        try {
            doacaoService.cancelarDoacao(doacaoId);
            return "Doação cancelada com sucesso!";
        } catch (Exception e) {
            return "Erro ao cancelar doação: " + e.getMessage();
        }
    }

    public List<Doacao> listarHistorico() {
        try {
            if (SessionContext.getInstance().getTipoPerfil() == TipoPerfil.FUNCIONARIO) {
                return doacaoDAO.listar();
            } else if (SessionContext.getInstance().getTipoPerfil() == TipoPerfil.DOADOR) {
                int doadorId = SessionContext.getInstance().getPessoaId();
                List<Doacao> todas = doacaoDAO.listar();
                List<Doacao> minhas = new ArrayList<>();
                for (Doacao d : todas) {
                    if (d.getDoador().getId() == doadorId) {
                        minhas.add(d);
                    }
                }
                return minhas;
            }
            return new ArrayList<>();
        } catch (SQLException e) {
            System.err.println("Erro ao listar histórico: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public List<Doacao> listarPorDoador(int doadorId) {
        try {
            List<Doacao> todas = doacaoDAO.listar();
            List<Doacao> doDoador = new ArrayList<>();
            for (Doacao d : todas) {
                if (d.getDoador() != null && d.getDoador().getId() == doadorId) {
                    doDoador.add(d);
                }
            }
            return doDoador;
        } catch (SQLException e) {
            System.err.println("Erro ao listar doações do doador: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
