package br.vianna.hemominas.service;

import br.vianna.hemominas.dao.impl.DoacaoDAO;
import br.vianna.hemominas.dao.impl.DoadorDAO;
import br.vianna.hemominas.dao.impl.UnidadeDAO;
import br.vianna.hemominas.model.Doacao;
import br.vianna.hemominas.model.Unidade;
import br.vianna.hemominas.model.domain.StatusDoacao;
import br.vianna.hemominas.model.user.Doador;
import java.sql.SQLException;
import java.time.LocalDate;

public class AgendamentoService {
    private final DoacaoDAO doacaoDAO;
    private final DoadorDAO doadorDAO;
    private final UnidadeDAO unidadeDAO;
    private final AptidaoService aptidaoService;

    public AgendamentoService() {
        this.doacaoDAO = new DoacaoDAO();
        this.doadorDAO = new DoadorDAO();
        this.unidadeDAO = new UnidadeDAO();
        this.aptidaoService = new AptidaoService();
    }

    public ResultadoAgendamento agendarDoacao(int doadorId, LocalDate dataAgendamento, int unidadeId) {
        if (dataAgendamento.isBefore(LocalDate.now())) {
            return ResultadoAgendamento.falha(
                "Data inválida: " + dataAgendamento + " está no passado. " +
                "Agendamentos devem ser para datas futuras."
            );
        }

        Doador doador;
        try {
            doador = doadorDAO.buscarPorId(doadorId);
            if (doador == null) {
                return ResultadoAgendamento.falha("Doador com ID " + doadorId + " não encontrado.");
            }
        } catch (SQLException e) {
            return ResultadoAgendamento.falha("Erro ao buscar doador: " + e.getMessage());
        }
        if (!doador.possuiIdadePermitida(dataAgendamento)) {
            return ResultadoAgendamento.falha(
                "Doador fora da faixa etária permitida. A idade deve ser entre 16 e 69 anos na data agendada."
            );
        }

        if (!doador.possuiPesoPermitido()) {
            return ResultadoAgendamento.falha(
                "Doador abaixo do peso mínimo permitido de 50 kg."
            );
        }

        if (!aptidaoService.isElegivel(doador, dataAgendamento)) {
            return ResultadoAgendamento.falha(
                "Doador não está apto para doar na data selecionada. Verifique o intervalo mínimo entre doações e o limite anual."
            );
        }

        Unidade unidade;
        try {
            unidade = unidadeDAO.buscarPorId(unidadeId);
            if (unidade == null) {
                return ResultadoAgendamento.falha("Unidade com ID " + unidadeId + " não encontrada.");
            }
        } catch (SQLException e) {
            return ResultadoAgendamento.falha("Erro ao buscar unidade: " + e.getMessage());
        }

        Doacao novaDoacao = new Doacao(
            0,
            doador,
            dataAgendamento,
            null,
            StatusDoacao.AGENDADA,
            null,
            unidade,
            null
        );

        try {
            doacaoDAO.inserir(novaDoacao);
            return ResultadoAgendamento.sucesso(
                "Doação agendada com sucesso para " + dataAgendamento + " na unidade " + unidade.getNome(),
                novaDoacao
            );
        } catch (SQLException e) {
            return ResultadoAgendamento.falha("Erro ao agendar doação: " + e.getMessage());
        }
    }

    public static class ResultadoAgendamento {
        private final boolean sucesso;
        private final String mensagem;
        private final Doacao doacao;

        private ResultadoAgendamento(boolean sucesso, String mensagem, Doacao doacao) {
            this.sucesso = sucesso;
            this.mensagem = mensagem;
            this.doacao = doacao;
        }

        public static ResultadoAgendamento sucesso(String mensagem, Doacao doacao) {
            return new ResultadoAgendamento(true, mensagem, doacao);
        }

        public static ResultadoAgendamento falha(String mensagem) {
            return new ResultadoAgendamento(false, mensagem, null);
        }

        public boolean isSucesso() {
            return sucesso;
        }

        public String getMensagem() {
            return mensagem;
        }

        public Doacao getDoacao() {
            return doacao;
        }

        @Override
        public String toString() {
            return (sucesso ? "SUCESSO" : "FALHA") + ": " + mensagem;
        }
    }
}
