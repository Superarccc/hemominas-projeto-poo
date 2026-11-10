package java.br.vianna.hemominas.model.user;

import java.br.vianna.hemominas.model.domain.SexoBiologico;
import java.br.vianna.hemominas.model.domain.TipoSanguineo;
import java.br.vianna.hemominas.model.Doacao;
import java.br.vianna.hemominas.model.domain.FatorRh;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Doador extends Pessoa {
    private SexoBiologico sexoBiologico;
    private double peso;
    private TipoSanguineo tipoSanguineo;
    private FatorRh fatorRh; 
    private List<Doacao> doacoes;

    public Doador(int id, String nome, String cpf, String telefone,
                  String email, LocalDate dataNascimento,
                  SexoBiologico sexoBiologico, double peso,
                  TipoSanguineo tipoSanguineo, FatorRh fatorRh) {

        super(id, nome, cpf, telefone, email, dataNascimento);

        this.sexoBiologico = sexoBiologico;
        this.peso = peso;
        this.tipoSanguineo = tipoSanguineo;
        this.fatorRh = fatorRh;
        this.doacoes = new ArrayList<>();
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

    public List<Doacao> getDoacoes() {
        return doacoes;
    }

    public void setDoacoes(List<Doacao> doacoes) {
        this.doacoes = doacoes;
    }

}