package java.br.vianna.hemominas.model.user;
import java.time.LocalDate;

public class Funcionario extends Pessoa{
    private String especialidade;

    public Funcionario(int id, String nome, String cpf, String telefone, String email, LocalDate dataNascimento, String especialidade) {
        super(id, nome, cpf, telefone, email, dataNascimento);
        this.especialidade = especialidade;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }
}
