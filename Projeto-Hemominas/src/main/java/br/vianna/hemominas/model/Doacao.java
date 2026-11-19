package br.vianna.hemominas.model;

import br.vianna.hemominas.model.domain.StatusDoacao;
import br.vianna.hemominas.model.user.Doador;
import br.vianna.hemominas.model.user.Funcionario;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Doacao {
    private int id;
    private Doador doador;
    private LocalDate dataAgendamento;
    private LocalDateTime dataEfetiva;
    private StatusDoacao status;
    private Funcionario funcionario;
    private Unidade unidade;
    private String identificadorBolsa;

    // Construtor 1: Para agendamentos iniciais (compatibilidade)
    public Doacao(int id, LocalDate dataAgendamento, StatusDoacao status, String identificadorBolsa) {
        this.id = id;
        this.dataAgendamento = dataAgendamento;
        this.status = status;
        this.identificadorBolsa = identificadorBolsa;
        this.doador = null;
        this.dataEfetiva = null;
        this.funcionario = null;
        this.unidade = null;
    }

    // Construtor 2: Completo (para carregamento do banco)
    public Doacao(int id, Doador doador, LocalDate dataAgendamento,
                  LocalDateTime dataEfetiva, StatusDoacao status,
                  Funcionario funcionario, Unidade unidade, String identificadorBolsa) {
        this.id = id;
        this.doador = doador;
        this.dataAgendamento = dataAgendamento;
        this.dataEfetiva = dataEfetiva;
        this.status = status;
        this.funcionario = funcionario;
        this.unidade = unidade;
        this.identificadorBolsa = identificadorBolsa;
    }

    // Getters e Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Doador getDoador() {
        return doador;
    }

    public void setDoador(Doador doador) {
        this.doador = doador;
    }

    public LocalDate getDataAgendamento() {
        return dataAgendamento;
    }

    public void setDataAgendamento(LocalDate dataAgendamento) {
        this.dataAgendamento = dataAgendamento;
    }

    public LocalDateTime getDataEfetiva() {
        return dataEfetiva;
    }

    public void setDataEfetiva(LocalDateTime dataEfetiva) {
        this.dataEfetiva = dataEfetiva;
    }

    public StatusDoacao getStatus() {
        return status;
    }

    public void setStatus(StatusDoacao status) {
        this.status = status;
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }

    public void setFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
    }

    public Unidade getUnidade() {
        return unidade;
    }

    public void setUnidade(Unidade unidade) {
        this.unidade = unidade;
    }

    public String getIdentificadorBolsa() {
        return identificadorBolsa;
    }

    public void setIdentificadorBolsa(String identificadorBolsa) {
        this.identificadorBolsa = identificadorBolsa;
    }
}