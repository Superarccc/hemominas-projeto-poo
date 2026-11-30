package br.vianna.hemominas.controller;

import br.vianna.hemominas.dao.impl.DoadorDAO;
import br.vianna.hemominas.model.user.Doador;
import br.vianna.hemominas.service.SessionContext;
import br.vianna.hemominas.model.domain.TipoPerfil;
import java.sql.SQLException;

public class DoadorController {
    private DoadorDAO doadorDAO;

    public DoadorController() {
        this.doadorDAO = new DoadorDAO();
    }

    public Doador buscarPorId(int id) {
        try {
            return doadorDAO.buscarPorId(id);
        } catch (SQLException e) {
            System.err.println("Erro ao buscar doador: " + e.getMessage());
            return null;
        }
    }

    public java.util.List<Doador> listarTodos() {
        if (SessionContext.getInstance().getTipoPerfil() != TipoPerfil.FUNCIONARIO) {
            throw new RuntimeException("Acesso restrito a funcionários.");
        }
        try {
            return doadorDAO.listar();
        } catch (SQLException e) {
            System.err.println("Erro ao listar doadores: " + e.getMessage());
            return new java.util.ArrayList<>();
        }
    }

    public Doador buscarMeuPerfil() {
        if (SessionContext.getInstance().getTipoPerfil() != TipoPerfil.DOADOR) {
            throw new RuntimeException("Acesso restrito a doadores.");
        }
        int doadorId = SessionContext.getInstance().getPessoaId();
        if (doadorId <= 0) {
            throw new RuntimeException("Sessão inválida.");
        }
        return buscarPorId(doadorId);
    }

    public boolean criarDoador(Doador doador) {
        if (SessionContext.getInstance().getTipoPerfil() != TipoPerfil.FUNCIONARIO) {
            throw new RuntimeException("Acesso restrito a funcionários.");
        }
        try {
            doadorDAO.inserir(doador);
            return true;
        } catch (SQLException e) {
            System.err.println("Erro ao criar doador: " + e.getMessage());
            return false;
        }
    }

    public boolean atualizarDoador(Doador doador) {
        try {
            if (SessionContext.getInstance().getTipoPerfil() == TipoPerfil.DOADOR) {
                int doadorId = SessionContext.getInstance().getPessoaId();
                if (doador.getId() != doadorId) {
                    throw new RuntimeException("Você só pode editar seu próprio perfil.");
                }
            }
            doadorDAO.atualizar(doador);
            return true;
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar doador: " + e.getMessage());
            return false;
        }
    }

    public java.util.List<Doador> buscarIndicadosPor(int doadorId) {
        try {
            return doadorDAO.buscarIndicadosPor(doadorId);
        } catch (SQLException e) {
            System.err.println("Erro ao buscar indicados: " + e.getMessage());
            return new java.util.ArrayList<>();
        }
    }
}
