package br.vianna.hemominas.controller;

import br.vianna.hemominas.dto.ResultadoAutenticacao;
import br.vianna.hemominas.model.user.Funcionario;
import br.vianna.hemominas.service.AutenticacaoService;
import java.time.LocalDate;

public class FuncionarioController {
    private final AutenticacaoService autenticacaoService;

    public FuncionarioController() {
        this.autenticacaoService = new AutenticacaoService();
    }

    public ResultadoAutenticacao registrarFuncionario(
            String nome,
            String cpf,
            String telefone,
            String email,
            String login,
            String senha) {

        if (nome == null || nome.trim().isEmpty()) {
            return ResultadoAutenticacao.falha("Nome do funcionário é obrigatório");
        }

        if (cpf == null || cpf.trim().isEmpty()) {
            return ResultadoAutenticacao.falha("CPF é obrigatório");
        }

        if (login == null || login.trim().isEmpty()) {
            return ResultadoAutenticacao.falha("Login é obrigatório");
        }

        if (senha == null || senha.isEmpty()) {
            return ResultadoAutenticacao.falha("Senha é obrigatória");
        }

        if (senha.length() < 6) {
            return ResultadoAutenticacao.falha("Senha deve ter no mínimo 6 caracteres");
        }

        try {
            Funcionario funcionario = new Funcionario(
                0,
                nome.trim(),
                cpf.trim(),
                telefone != null ? telefone.trim() : "",
                email != null ? email.trim() : "",
                LocalDate.now(),
                "Funcionário"
            );

            return autenticacaoService.cadastrarFuncionario(funcionario, login.trim(), senha);

        } catch (Exception ex) {
            return ResultadoAutenticacao.falha("Erro ao registrar funcionário: " + ex.getMessage());
        }
    }
}
