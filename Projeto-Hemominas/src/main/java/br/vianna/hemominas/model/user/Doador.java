package br.vianna.hemominas.model.user;

import br.vianna.hemominas.model.Doacao;
import br.vianna.hemominas.model.domain.FatorRh;
import br.vianna.hemominas.model.domain.SexoBiologico;
import br.vianna.hemominas.model.domain.TipoSanguineo;
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

public class Doador extends Pessoa {
    private SexoBiologico sexoBiologico;
    private double peso;
    private TipoSanguineo tipoSanguineo;
    private FatorRh fatorRh;
    private String codigoConvite;
    private Doador indicadoPor;
    private List<Doacao> doacoes;
    private LocalDate dataCadastro = LocalDate.now();

    public Doador(int id, String nome, String cpf, String telefone,
                  String email, LocalDate dataNascimento,
                  SexoBiologico sexoBiologico, double peso,
                  TipoSanguineo tipoSanguineo, FatorRh fatorRh) {
        super(id, nome, cpf, telefone, email, dataNascimento);
        this.sexoBiologico = sexoBiologico;
        this.peso = peso;
        this.tipoSanguineo = tipoSanguineo;
        this.fatorRh = fatorRh;
        this.codigoConvite = "";
        this.indicadoPor = null;
        this.doacoes = new ArrayList<>();
    }

    public Doador(int id, String nome, String cpf, String telefone,
                  String email, LocalDate dataNascimento,
                  SexoBiologico sexoBiologico, double peso,
                  TipoSanguineo tipoSanguineo, FatorRh fatorRh,
                  String codigoConvite, Doador indicadoPor) {
        super(id, nome, cpf, telefone, email, dataNascimento);
        this.sexoBiologico = sexoBiologico;
        this.peso = peso;
        this.tipoSanguineo = tipoSanguineo;
        this.fatorRh = fatorRh;
        this.codigoConvite = codigoConvite;
        this.indicadoPor = indicadoPor;
        this.doacoes = new ArrayList<>();
    }
    public boolean possuiIdadePermitida() {
        return possuiIdadePermitida(LocalDate.now());
    }

    public boolean possuiIdadePermitida(LocalDate dataReferencia) {
        if (getDataNascimento() == null || dataReferencia == null) {
            return false;
        }

        int idade = Period.between(
            getDataNascimento(),
            dataReferencia
        ).getYears();

        return idade >= 16 && idade <= 69;
    }

    public boolean possuiPesoPermitido() {
        return peso >= 50.0;
    }

    public boolean estaAptoParaDoar() {
        return estaAptoParaDoar(LocalDate.now());
    }

    public boolean estaAptoParaDoar(LocalDate dataReferencia) {
        return possuiIdadePermitida(dataReferencia)
                && possuiPesoPermitido();
    }

    public SexoBiologico getSexoBiologico() {
        return sexoBiologico;
    }

    public void setSexoBiologico(SexoBiologico sexoBiologico) {
        this.sexoBiologico = sexoBiologico;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public TipoSanguineo getTipoSanguineo() {
        return tipoSanguineo;
    }

    public void setTipoSanguineo(TipoSanguineo tipoSanguineo) {
        this.tipoSanguineo = tipoSanguineo;
    }

    public FatorRh getFatorRh() {
        return fatorRh;
    }

    public void setFatorRh(FatorRh fatorRh) {
        this.fatorRh = fatorRh;
    }

    public String getCodigoConvite() {
        return codigoConvite;
    }

    public void setCodigoConvite(String codigoConvite) {
        this.codigoConvite = codigoConvite;
    }

    public Doador getIndicadoPor() {
        return indicadoPor;
    }

    public void setIndicadoPor(Doador indicadoPor) {
        this.indicadoPor = indicadoPor;
    }

    public List<Doacao> getDoacoes() {
        return doacoes;
    }

    public void setDoacoes(List<Doacao> doacoes) {
        this.doacoes = doacoes;
    }

    public LocalDate getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDate dataCadastro) {
        this.dataCadastro = dataCadastro;
    }
}