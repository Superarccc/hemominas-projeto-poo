package br.vianna.hemominas.dto;
import br.vianna.hemominas.model.domain.TipoPerfil;

public class ResultadoAutenticacao {
    private final boolean sucesso;
    private final String mensagem;
    private final Integer credencialId;
    private final Integer pessoaId;
    private final String nomePessoa;
    private final TipoPerfil tipoPerfil;

    private ResultadoAutenticacao(boolean sucesso, String mensagem, Integer credencialId,
                                  Integer pessoaId, String nomePessoa, TipoPerfil tipoPerfil) {
        this.sucesso = sucesso;
        this.mensagem = mensagem;
        this.credencialId = credencialId;
        this.pessoaId = pessoaId;
        this.nomePessoa = nomePessoa;
        this.tipoPerfil = tipoPerfil;
    }

    public static ResultadoAutenticacao sucesso(Integer credencialId, Integer pessoaId,
                                               String nomePessoa, TipoPerfil tipoPerfil) {
        return new ResultadoAutenticacao(true, "Autenticação realizada com sucesso",
                credencialId, pessoaId, nomePessoa, tipoPerfil);
    }

    public static ResultadoAutenticacao falha(String mensagem) {
        return new ResultadoAutenticacao(false, mensagem, null, null, null, null);
    }

    public boolean isSucesso() {
        return sucesso;
    }

    public String getMensagem() {
        return mensagem;
    }

    public Integer getCredencialId() {
        return credencialId;
    }

    public Integer getPessoaId() {
        return pessoaId;
    }

    public String getNomePessoa() {
        return nomePessoa;
    }

    public TipoPerfil getTipoPerfil() {
        return tipoPerfil;
    }

    @Override
    public String toString() {
        return "ResultadoAutenticacao{" +
                "sucesso=" + sucesso +
                ", mensagem='" + mensagem + '\'' +
                ", tipoPerfil=" + tipoPerfil +
                '}';
    }
}
