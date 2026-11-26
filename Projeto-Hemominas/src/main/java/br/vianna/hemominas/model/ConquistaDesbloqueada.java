package br.vianna.hemominas.model;

import br.vianna.hemominas.model.user.Doador;
import java.time.LocalDateTime;


public class ConquistaDesbloqueada {
    private int id;
    private Doador doador;
    private Conquista conquista;
    private LocalDateTime dataDesbloqueio;


    public ConquistaDesbloqueada(Doador doador, Conquista conquista) {
        this.id = 0;
        this.doador = doador;
        this.conquista = conquista;
        this.dataDesbloqueio = null;
    }

    
    public ConquistaDesbloqueada(int id, Doador doador, Conquista conquista, LocalDateTime dataDesbloqueio) {
        this.id = id;
        this.doador = doador;
        this.conquista = conquista;
        this.dataDesbloqueio = dataDesbloqueio;
    }

    
    public int getId() {
        return id;
    }

    public Doador getDoador() {
        return doador;
    }

    public Conquista getConquista() {
        return conquista;
    }

    public LocalDateTime getDataDesbloqueio() {
        return dataDesbloqueio;
    }


    public void setId(int id) {
        this.id = id;
    }

    public void setDoador(Doador doador) {
        this.doador = doador;
    }

    public void setConquista(Conquista conquista) {
        this.conquista = conquista;
    }

    public void setDataDesbloqueio(LocalDateTime dataDesbloqueio) {
        this.dataDesbloqueio = dataDesbloqueio;
    }

    @Override
    public String toString() {
        return "ConquistaDesbloqueada{" +
                "id=" + id +
                ", doador=" + (doador != null ? doador.getNome() : "null") +
                ", conquista=" + (conquista != null ? conquista.getNome() : "null") +
                ", dataDesbloqueio=" + dataDesbloqueio +
                '}';
    }
}
