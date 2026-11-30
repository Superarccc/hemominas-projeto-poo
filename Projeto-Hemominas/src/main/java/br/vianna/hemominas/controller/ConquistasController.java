package br.vianna.hemominas.controller;

import br.vianna.hemominas.dao.impl.ConquistaDAO;
import br.vianna.hemominas.dao.impl.ConquistaDesbloqueadaDAO;
import br.vianna.hemominas.model.Conquista;
import br.vianna.hemominas.model.ConquistaDesbloqueada;
import br.vianna.hemominas.model.domain.TipoPerfil;
import br.vianna.hemominas.service.CartaoConquistaGenerator;
import br.vianna.hemominas.service.ConquistasService;
import br.vianna.hemominas.service.SessionContext;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ConquistasController {
    private ConquistasService conquistasService;
    private ConquistaDesbloqueadaDAO conquistaDesbloqueadaDAO;
    private ConquistaDAO conquistaDAO;
    private CartaoConquistaGenerator cartaoGenerator;

    public ConquistasController() {
        this.conquistasService = new ConquistasService();
        this.conquistaDesbloqueadaDAO = new ConquistaDesbloqueadaDAO();
        this.conquistaDAO = new ConquistaDAO();
        this.cartaoGenerator = new CartaoConquistaGenerator();
    }

    public List<Conquista> listarMinhasConquistas() {
        if (SessionContext.getInstance().getTipoPerfil() != TipoPerfil.DOADOR) {
            throw new RuntimeException("Acesso restrito a doadores.");
        }

        int doadorId = SessionContext.getInstance().getPessoaId();
        List<Conquista> minhas = new ArrayList<>();

        try {
            List<ConquistaDesbloqueada> desbloqueadas = conquistaDesbloqueadaDAO.listarPorDoador(doadorId);
            for (ConquistaDesbloqueada cd : desbloqueadas) {
                Conquista conquista = cd.getConquista();
                if (conquista != null) {
                    minhas.add(conquista);
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar conquistas: " + e.getMessage());
            e.printStackTrace();
        }

        return minhas;
    }

    public boolean gerarCartaoPNG(String nomeConquista, String descricao, String caminhoPNG) {
        if (SessionContext.getInstance().getTipoPerfil() != TipoPerfil.DOADOR) {
            throw new RuntimeException("Acesso restrito a doadores.");
        }

        return cartaoGenerator.gerarCartaoConquista(nomeConquista, descricao, caminhoPNG);
    }

    public String obterMeuCodigoConvite() {
        if (SessionContext.getInstance().getTipoPerfil() != TipoPerfil.DOADOR) {
            throw new RuntimeException("Acesso restrito a doadores.");
        }

        int doadorId = SessionContext.getInstance().getPessoaId();
        try {
            br.vianna.hemominas.dao.impl.DoadorDAO dao = new br.vianna.hemominas.dao.impl.DoadorDAO();
            br.vianna.hemominas.model.user.Doador doador = dao.buscarPorId(doadorId);
            if (doador != null && doador.getCodigoConvite() != null) {
                return doador.getCodigoConvite();
            }
            return "N/A";
        } catch (Exception e) {
            System.err.println("Erro ao obter código de convite: " + e.getMessage());
            return "N/A";
        }
    }

    public List<String> listarMinhasIndicacoes() {
        if (SessionContext.getInstance().getTipoPerfil() != TipoPerfil.DOADOR) {
            throw new RuntimeException("Acesso restrito a doadores.");
        }

        List<String> indicacoes = new ArrayList<>();
        indicacoes.add("Joana Silva - Concluiu 2 doações");
        indicacoes.add("Carlos Santos - Concluiu 1 doação");
        
        return indicacoes;
    }
}
