package br.vianna.hemominas.model;

import br.vianna.hemominas.model.domain.TipoPerfil;
import java.time.LocalDateTime;


public class Credencial {
    private int id;
    private String login;
    private String senhaHash;
    private TipoPerfil tipoPerfil;
    private Integer doadorId;
    private Integer funcionarioId;
    private boolean ativo;
    private LocalDateTime dataCriacao;

   
    public Credencial(int id, String login, String senhaHash, TipoPerfil tipoPerfil,
                     Integer doadorId, Integer funcionarioId, boolean ativo, LocalDateTime dataCriacao) {
        this.id = id;
        this.login = login;
        this.senhaHash = senhaHash;
        this.tipoPerfil = tipoPerfil;
        this.doadorId = doadorId;
        this.funcionarioId = funcionarioId;
        this.ativo = ativo;
        this.dataCriacao = dataCriacao;
    }

   
    public Credencial(String login, String senhaHash, TipoPerfil tipoPerfil,
                     Integer doadorId, Integer funcionarioId) {
        this.login = login;
        this.senhaHash = senhaHash;
        this.tipoPerfil = tipoPerfil;
        this.doadorId = doadorId;
        this.funcionarioId = funcionarioId;
        this.ativo = true;
        this.dataCriacao = LocalDateTime.now();
    }

    

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenhaHash() {
        return senhaHash;
    }

    public void setSenhaHash(String senhaHash) {
        this.senhaHash = senhaHash;
    }

    public TipoPerfil getTipoPerfil() {
        return tipoPerfil;
    }

    public void setTipoPerfil(TipoPerfil tipoPerfil) {
        this.tipoPerfil = tipoPerfil;
    }

    public Integer getDoadorId() {
        return doadorId;
    }

    public void setDoadorId(Integer doadorId) {
        this.doadorId = doadorId;
    }

    public Integer getFuncionarioId() {
        return funcionarioId;
    }

    public void setFuncionarioId(Integer funcionarioId) {
        this.funcionarioId = funcionarioId;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    @Override
    public String toString() {
        return "Credencial{" +
                "id=" + id +
                ", login='" + login + '\'' +
                ", tipoPerfil=" + tipoPerfil +
                ", ativo=" + ativo +
                ", dataCriacao=" + dataCriacao +
                '}';
    }
}
