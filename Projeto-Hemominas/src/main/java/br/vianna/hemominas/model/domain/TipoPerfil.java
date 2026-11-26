package br.vianna.hemominas.model.domain;


public enum TipoPerfil {
    DOADOR("Doador"),
    FUNCIONARIO("Funcionário");

    private final String descricao;

    TipoPerfil(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
