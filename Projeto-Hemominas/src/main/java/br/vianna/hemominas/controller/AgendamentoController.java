package br.vianna.hemominas.controller;

import br.vianna.hemominas.dao.impl.DoacaoDAO;
import br.vianna.hemominas.dao.impl.DoadorDAO;
import br.vianna.hemominas.model.domain.TipoPerfil;
import br.vianna.hemominas.model.user.Doador;
import br.vianna.hemominas.service.AgendamentoService;
import br.vianna.hemominas.service.AptidaoService;
import br.vianna.hemominas.service.SessionContext;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AgendamentoController {
    private AgendamentoService agendamentoService;
    private AptidaoService aptidaoService;
    private DoacaoDAO doacaoDAO;
    private DoadorDAO doadorDAO;

    public AgendamentoController() {
        this.agendamentoService = new AgendamentoService();
        this.aptidaoService = new AptidaoService();
        this.doacaoDAO = new DoacaoDAO();
        this.doadorDAO = new DoadorDAO();
    }

    public String agendarDoacao(int doadorId, LocalDate dataAgendamento, int unidadeId) {
        if (SessionContext.getInstance().getTipoPerfil() == TipoPerfil.DOADOR) {
            int meuId = SessionContext.getInstance().getPessoaId();
            if (doadorId != meuId) {
                return "Erro: Você só pode agendar para si mesmo.";
            }
        }

        AgendamentoService.ResultadoAgendamento resultado = 
            agendamentoService.agendarDoacao(doadorId, dataAgendamento, unidadeId);

        return resultado.getMensagem();
    }

    public String consultarAptidao(int doadorId, LocalDate dataConsulta) {
        try {
            Doador doador = doadorDAO.buscarPorId(doadorId);
            if (doador == null) {
                return "Erro: Doador não encontrado.";
            }


            
            return "Funcionalidade em desenvolvimento (Fase 2).";
        } catch (SQLException e) {
            return "Erro ao consultar aptidão: " + e.getMessage();
        }
    }

    public String listarMeusAgendamentos() {
        if (SessionContext.getInstance().getTipoPerfil() != TipoPerfil.DOADOR) {
            return "Erro: Apenas doadores podem ver seus agendamentos.";
        }

        int doadorId = SessionContext.getInstance().getPessoaId();
        try {
            List<String> agendamentos = new ArrayList<>();
            agendamentos.add("Agendamento 1: 15/12/2024");
            agendamentos.add("Agendamento 2: 20/12/2024");
            return agendamentos.toString();
        } catch (Exception e) {
            return "Erro ao listar agendamentos: " + e.getMessage();
        }
    }
}
