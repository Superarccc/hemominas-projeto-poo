package br.vianna.hemominas.controller;

import br.vianna.hemominas.dto.ResultadoAutenticacao;
import br.vianna.hemominas.model.domain.TipoPerfil;
import br.vianna.hemominas.service.AutenticacaoService;
import br.vianna.hemominas.service.SessionContext;
import br.vianna.hemominas.view.LoginView;
import br.vianna.hemominas.view.MenuDoadorView;
import br.vianna.hemominas.view.MenuFuncionarioView;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class LoginController {
    private JFrame frameLogin;
    private LoginView loginView;
    private AutenticacaoService autenticacaoService;

    public LoginController(JFrame frameLogin, LoginView loginView) {
        this.frameLogin = frameLogin;
        this.loginView = loginView;
        this.autenticacaoService = new AutenticacaoService();
        setupListeners();
    }

    private void setupListeners() {
        loginView.adicionarActionListenerBotaoEntrar(e -> processarLogin());
        
        loginView.adicionarMouseListenerMostrarSenha(new java.awt.event.MouseAdapter() {
            @Override
            public void mousePressed(java.awt.event.MouseEvent evt) {
                loginView.mostrarSenha(true);
            }

            @Override
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                loginView.mostrarSenha(false);
            }
        });
    }

    private void processarLogin() {
        String usuario = loginView.getUsuario();
        String senha = new String(loginView.getSenha());

        if (usuario.isEmpty() || senha.isEmpty()) {
            loginView.exibirMensagem("Por favor, preencha todos os campos.", true);
            return;
        }

        loginView.setHabilitado(false);

        new Thread(() -> {
            try {
                ResultadoAutenticacao resultado = autenticacaoService.autenticar(usuario, senha);

                SwingUtilities.invokeLater(() -> {
                    if (resultado.isSucesso()) {
                        SessionContext.getInstance().setAutenticacao(resultado);
                        loginView.exibirMensagem("Login realizado com sucesso!", false);

                        if (resultado.getTipoPerfil() == TipoPerfil.FUNCIONARIO) {
                            abrirMenuView();
                        } else if (resultado.getTipoPerfil() == TipoPerfil.DOADOR) {
                            abrirMenuDoadorView();
                        }
                    } else {
                        loginView.exibirMensagem(resultado.getMensagem(), true);
                        loginView.setHabilitado(true);
                    }
                });
            } catch (Exception ex) {
                SwingUtilities.invokeLater(() -> {
                    loginView.exibirMensagem("Erro ao conectar: " + ex.getMessage(), true);
                    loginView.setHabilitado(true);
                });
            }
        }).start();
    }

    private void abrirMenuView() {
        frameLogin.dispose();
        SwingUtilities.invokeLater(() -> {
            try {
                MenuFuncionarioView menuFuncionario = new MenuFuncionarioView();
                menuFuncionario.setVisible(true);
            } catch (Exception ex) {
                System.err.println("ERRO ao abrir MenuFuncionarioView: " + ex.getMessage());
                ex.printStackTrace();
            }
        });
    }

    private void abrirMenuDoadorView() {
        frameLogin.dispose();
        SwingUtilities.invokeLater(() -> {
            try {
                MenuDoadorView menuDoador = new MenuDoadorView();
                menuDoador.setVisible(true);
            } catch (Exception ex) {
                System.err.println("ERRO ao abrir MenuDoadorView: " + ex.getMessage());
                ex.printStackTrace();
            }
        });
    }
}
