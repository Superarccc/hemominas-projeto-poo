package java.br.vianna.hemominas.model;

import java.br.vianna.hemominas.model.domain.StatusDoacao;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Doacao {
    private int id;
    private LocalDateTime dataAgendamento;
    private StatusDoacao status;
    private String identificadorBolsa;

    public Doacao(int id, LocalDateTime dataAgendamento, StatusDoacao status, String identificadorBolsa) {
        this.id = id;
        this.dataAgendamento = dataAgendamento;
        this.status = status;
        this.identificadorBolsa = identificadorBolsa;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDateTime getDataAgendamento() {
        return dataAgendamento;
    }

    public void setDataAgendamento(LocalDateTime dataAgendamento) {
        this.dataAgendamento = dataAgendamento;
    }

    public StatusDoacao getStatus() {
        return status;
    }

    public void setStatus(StatusDoacao status) {
        this.status = status;
    }

    public String getIdentificadorBolsa() {
        return identificadorBolsa;
    }

    public void setIdentificadorBolsa(String identificadorBolsa) {
        this.identificadorBolsa = identificadorBolsa;
    }
}