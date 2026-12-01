package br.vianna.hemominas.service;

import br.vianna.hemominas.dao.impl.CredencialDAO;
import br.vianna.hemominas.dao.impl.DoadorDAO;
import br.vianna.hemominas.dao.impl.FuncionarioDAO;
import br.vianna.hemominas.model.Credencial;
import br.vianna.hemominas.model.domain.TipoPerfil;
import br.vianna.hemominas.dto.ResultadoAutenticacao;
import br.vianna.hemominas.model.user.Doador;
import br.vianna.hemominas.model.user.Funcionario;
import br.vianna.hemominas.util.ConnectionFactory;
import br.vianna.hemominas.util.SenhaUtil;
import java.sql.Connection;
import java.sql.SQLException;

public class AutenticacaoService {
    private final CredencialDAO credencialDAO;
    private final DoadorDAO doadorDAO;
    private final FuncionarioDAO funcionarioDAO;

    public AutenticacaoService() {
        this.credencialDAO = new CredencialDAO();
        this.doadorDAO = new DoadorDAO();
        this.funcionarioDAO = new FuncionarioDAO();
    }

    public ResultadoAutenticacao autenticar(String login, String senha) {
        if (login == null || login.trim().isEmpty()) {
            return ResultadoAutenticacao.falha("Login não pode estar vazio");
        }

        if (senha == null || senha.isEmpty()) {
            return ResultadoAutenticacao.falha("Senha não pode estar vazia");
        }

        try {
            Credencial credencial = credencialDAO.buscarPorLogin(login);

            if (credencial == null) {
                return ResultadoAutenticacao.falha("Usuário não encontrado");
            }

            if (!credencial.isAtivo()) {
                return ResultadoAutenticacao.falha("Conta desativada");
            }

            if (!SenhaUtil.verificarSenha(senha, credencial.getSenhaHash())) {
                return ResultadoAutenticacao.falha("Senha incorreta");
            }

            return recuperarDadosPessoa(credencial);

        } catch (SQLException e) {
            return ResultadoAutenticacao.falha("Erro ao buscar credencial: " + e.getMessage());
        }
    }

    private ResultadoAutenticacao recuperarDadosPessoa(Credencial credencial) {
        try {
            TipoPerfil tipoPerfil = credencial.getTipoPerfil();

            if (tipoPerfil == TipoPerfil.DOADOR) {
                Integer doadorId = credencial.getDoadorId();
                if (doadorId == null) {
                    return ResultadoAutenticacao.falha("Credencial de doador sem vínculo a doador");
                }

                Doador doador = doadorDAO.buscarPorId(doadorId);
                if (doador == null) {
                    return ResultadoAutenticacao.falha("Doador não encontrado");
                }

                return ResultadoAutenticacao.sucesso(
                    credencial.getId(),
                    doador.getId(),
                    doador.getNome(),
                    TipoPerfil.DOADOR
                );

            } else if (tipoPerfil == TipoPerfil.FUNCIONARIO) {
                Integer funcionarioId = credencial.getFuncionarioId();
                if (funcionarioId == null) {
                    return ResultadoAutenticacao.falha("Credencial de funcionário sem vínculo a funcionário");
                }

                Funcionario funcionario = funcionarioDAO.buscarPorId(funcionarioId);
                if (funcionario == null) {
                    return ResultadoAutenticacao.falha("Funcionário não encontrado");
                }

                return ResultadoAutenticacao.sucesso(
                    credencial.getId(),
                    funcionario.getId(),
                    funcionario.getNome(),
                    TipoPerfil.FUNCIONARIO
                );

            } else {
                return ResultadoAutenticacao.falha("Tipo de perfil desconhecido");
            }

        } catch (SQLException e) {
            return ResultadoAutenticacao.falha("Erro ao recuperar dados da pessoa: " + e.getMessage());
        }
    }

    public ResultadoAutenticacao alterarSenha(String login, String senhaAtual, String novaSenha) {
        if (login == null || login.trim().isEmpty()) {
            return ResultadoAutenticacao.falha("Login não pode estar vazio");
        }

        if (senhaAtual == null || senhaAtual.isEmpty()) {
            return ResultadoAutenticacao.falha("Senha atual não pode estar vazia");
        }

        if (novaSenha == null || novaSenha.isEmpty()) {
            return ResultadoAutenticacao.falha("Nova senha não pode estar vazia");
        }

        try {
            Credencial credencial = credencialDAO.buscarPorLogin(login);

            if (credencial == null) {
                return ResultadoAutenticacao.falha("Usuário não encontrado");
            }

            if (!credencial.isAtivo()) {
                return ResultadoAutenticacao.falha("Conta desativada");
            }

            if (!SenhaUtil.verificarSenha(senhaAtual, credencial.getSenhaHash())) {
                return ResultadoAutenticacao.falha("Senha atual incorreta");
            }

            if (senhaAtual.equals(novaSenha)) {
                return ResultadoAutenticacao.falha("Nova senha não pode ser igual à senha atual");
            }

            String novoSenhaHash = SenhaUtil.gerarHash(novaSenha);

            credencialDAO.atualizarSenha(credencial.getId(), novoSenhaHash);

            return recuperarDadosPessoa(credencial);

        } catch (SQLException e) {
            return ResultadoAutenticacao.falha("Erro ao alterar senha: " + e.getMessage());
        }
    }

    public ResultadoAutenticacao cadastrarDoador(Doador doador, String login, String senha) {
        if (doador == null) {
            return ResultadoAutenticacao.falha("Doador não pode ser nulo");
        }

        if (login == null || login.trim().isEmpty()) {
            return ResultadoAutenticacao.falha("Login não pode estar vazio");
        }

        if (senha == null || senha.isEmpty()) {
            return ResultadoAutenticacao.falha("Senha não pode estar vazia");
        }

        Connection conn = null;
        try {
            if (credencialDAO.existeLogin(login)) {
                return ResultadoAutenticacao.falha("Login já existe no sistema");
            }

            conn = ConnectionFactory.obterConexao();
            conn.setAutoCommit(false);

            try {
                doadorDAO.inserir(doador, conn);

                if (doador.getId() <= 0) {
                    throw new SQLException("Erro ao gerar ID do doador");
                }

                String senhaHash = SenhaUtil.gerarHash(senha);

                Credencial credencial = new Credencial(
                    login,
                    senhaHash,
                    TipoPerfil.DOADOR,
                    doador.getId(),
                    null
                );
                credencialDAO.inserir(credencial, conn);

                conn.commit();

                return ResultadoAutenticacao.sucesso(
                    credencial.getId(),
                    doador.getId(),
                    doador.getNome(),
                    TipoPerfil.DOADOR
                );

            } catch (SQLException e) {
                conn.rollback();
                return ResultadoAutenticacao.falha("Erro ao cadastrar doador: " + e.getMessage());
            }

        } catch (SQLException e) {
            return ResultadoAutenticacao.falha("Erro na conexão ao cadastrar doador: " + e.getMessage());
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                }
            }
        }
    }

    public ResultadoAutenticacao cadastrarFuncionario(Funcionario funcionario, String login, String senha) {
        if (funcionario == null) {
            return ResultadoAutenticacao.falha("Funcionário não pode ser nulo");
        }

        if (login == null || login.trim().isEmpty()) {
            return ResultadoAutenticacao.falha("Login não pode estar vazio");
        }

        if (senha == null || senha.isEmpty()) {
            return ResultadoAutenticacao.falha("Senha não pode estar vazia");
        }

        Connection conn = null;
        try {
            if (credencialDAO.existeLogin(login)) {
                return ResultadoAutenticacao.falha("Login já existe no sistema");
            }

            conn = ConnectionFactory.obterConexao();
            conn.setAutoCommit(false);

            try {
                funcionarioDAO.inserir(funcionario, conn);

                if (funcionario.getId() <= 0) {
                    throw new SQLException("Erro ao gerar ID do funcionário");
                }

                String senhaHash = SenhaUtil.gerarHash(senha);

                Credencial credencial = new Credencial(
                    login,
                    senhaHash,
                    TipoPerfil.FUNCIONARIO,
                    null,
                    funcionario.getId()
                );
                credencialDAO.inserir(credencial, conn);

                conn.commit();

                return ResultadoAutenticacao.sucesso(
                    credencial.getId(),
                    funcionario.getId(),
                    funcionario.getNome(),
                    TipoPerfil.FUNCIONARIO
                );

            } catch (SQLException e) {
                conn.rollback();
                return ResultadoAutenticacao.falha("Erro ao cadastrar funcionário: " + e.getMessage());
            }

        } catch (SQLException e) {
            return ResultadoAutenticacao.falha("Erro na conexão ao cadastrar funcionário: " + e.getMessage());
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                }
            }
        }
    }
}
