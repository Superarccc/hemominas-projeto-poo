package br.vianna.hemominas.service;

import br.vianna.hemominas.dto.ResultadoAutenticacao;
import br.vianna.hemominas.model.domain.TipoPerfil;

public class SessionContext {
    private static SessionContext instancia;
    private ResultadoAutenticacao autenticacao;

    private SessionContext() {
    }

    public static synchronized SessionContext getInstance() {
        if (instancia == null) {
            instancia = new SessionContext();
        }
        return instancia;
    }

    public void setAutenticacao(ResultadoAutenticacao autenticacao) {
        this.autenticacao = autenticacao;
    }

    public ResultadoAutenticacao getAutenticacao() {
        return autenticacao;
    }

    public boolean isAutenticado() {
        return autenticacao != null && autenticacao.isSucesso();
    }

    public int getPessoaId() {
        return isAutenticado() ? autenticacao.getPessoaId() : -1;
    }

    public String getNomePessoa() {
        return isAutenticado() ? autenticacao.getNomePessoa() : null;
    }

    public TipoPerfil getTipoPerfil() {
        return isAutenticado() ? autenticacao.getTipoPerfil() : null;
    }

    public boolean isFuncionario() {
        return isAutenticado() && autenticacao.getTipoPerfil() == TipoPerfil.FUNCIONARIO;
    }

    public boolean isDoador() {
        return isAutenticado() && autenticacao.getTipoPerfil() == TipoPerfil.DOADOR;
    }

    public void limpar() {
        autenticacao = null;
    }
}
