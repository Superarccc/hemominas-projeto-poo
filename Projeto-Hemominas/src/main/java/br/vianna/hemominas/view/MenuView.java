package br.vianna.hemominas.view;

import br.vianna.hemominas.model.domain.TipoPerfil;
import br.vianna.hemominas.service.SessionContext;

import java.awt.CardLayout;


public class MenuView extends javax.swing.JFrame {

    private CardLayout cardLayout;
    private javax.swing.JPanel cardPanel;


    public MenuView() {

        if (SessionContext.getInstance().getTipoPerfil() != TipoPerfil.FUNCIONARIO) {
            throw new RuntimeException("Acesso restrito a funcionários.");
        }
        initComponents();
        configurarAparencia();
    }


    @SuppressWarnings("unchecked")

    private void initComponents() {

        jMenuBar1 = new javax.swing.JMenuBar();
        jMenuCadastro = new javax.swing.JMenu();
        jMenuItemCadastroDoador = new javax.swing.JMenuItem();
        jMenuItemConsultarDoador = new javax.swing.JMenuItem();
        jMenuItemCadastroFuncionario = new javax.swing.JMenuItem();
        jSeparator1 = new javax.swing.JSeparator();
        jMenuDoações = new javax.swing.JMenu();
        jMenuItemAgendamento = new javax.swing.JMenuItem();
        jMenuItemTriagem = new javax.swing.JMenuItem();
        jMenuItemRegistroDoacao = new javax.swing.JMenuItem();
        jMenuItemHistoricoDoacao = new javax.swing.JMenuItem();
        jSeparator2 = new javax.swing.JSeparator();
        jMenuItemBuscaAtiva = new javax.swing.JMenuItem();
        jMenuRelatorio = new javax.swing.JMenu();
        jMenuItemRelatorios = new javax.swing.JMenuItem();
        jMenuSair = new javax.swing.JMenu();
        jMenuItemLogout = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Hemominas - Área do Funcionário");
        setSize(900, 650);
        setLocationRelativeTo(null);


        jMenuCadastro.setText("Cadastro");
        jMenuCadastro.setFont(new java.awt.Font("SansSerif", 0, 11));

        jMenuItemCadastroDoador.setText("Cadastrar Doador");
        jMenuItemCadastroDoador.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemCadastroDoadorActionPerformed(evt);
            }
        });
        jMenuCadastro.add(jMenuItemCadastroDoador);

        jMenuItemConsultarDoador.setText("Consultar Doador");
        jMenuItemConsultarDoador.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemConsultarDoadorActionPerformed(evt);
            }
        });
        jMenuCadastro.add(jMenuItemConsultarDoador);

        jMenuItemCadastroFuncionario.setText("Cadastrar Funcionário");
        jMenuItemCadastroFuncionario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemCadastroFuncionarioActionPerformed(evt);
            }
        });
        jMenuCadastro.add(jMenuItemCadastroFuncionario);

        jMenuCadastro.add(jSeparator1);
        jMenuBar1.add(jMenuCadastro);


        jMenuDoações.setText("Doações");
        jMenuDoações.setFont(new java.awt.Font("SansSerif", 0, 11));

        jMenuItemAgendamento.setText("Agendamento");
        jMenuItemAgendamento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemAgendamentoActionPerformed(evt);
            }
        });
        jMenuDoações.add(jMenuItemAgendamento);

        jMenuItemTriagem.setText("Triagem e Avaliação");
        jMenuItemTriagem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemTriagemActionPerformed(evt);
            }
        });
        jMenuDoações.add(jMenuItemTriagem);

        jMenuItemRegistroDoacao.setText("Registro de Doação");
        jMenuItemRegistroDoacao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemRegistroDoacaoActionPerformed(evt);
            }
        });
        jMenuDoações.add(jMenuItemRegistroDoacao);

        jMenuItemHistoricoDoacao.setText("Histórico de Doações");
        jMenuItemHistoricoDoacao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemHistoricoDoacaoActionPerformed(evt);
            }
        });
        jMenuDoações.add(jMenuItemHistoricoDoacao);

        jMenuDoações.add(jSeparator2);

        jMenuItemBuscaAtiva.setText("Busca Ativa de Doadores");
        jMenuItemBuscaAtiva.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemBuscaAtivaActionPerformed(evt);
            }
        });
        jMenuDoações.add(jMenuItemBuscaAtiva);
        jMenuBar1.add(jMenuDoações);


        jMenuRelatorio.setText("Relatório");
        jMenuRelatorio.setFont(new java.awt.Font("SansSerif", 0, 11));

        jMenuItemRelatorios.setText("Visualizar Relatórios");
        jMenuItemRelatorios.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemRelatoriosActionPerformed(evt);
            }
        });
        jMenuRelatorio.add(jMenuItemRelatorios);
        jMenuBar1.add(jMenuRelatorio);


        jMenuSair.setText("Sair");
        jMenuSair.setFont(new java.awt.Font("SansSerif", 0, 11));

        jMenuItemLogout.setText("Logout");
        jMenuItemLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemLogoutActionPerformed(evt);
            }
        });
        jMenuSair.add(jMenuItemLogout);
        jMenuBar1.add(jMenuSair);

        setJMenuBar(jMenuBar1);


        cardLayout = new CardLayout();
        cardPanel = new javax.swing.JPanel(cardLayout);
        cardPanel.setBackground(new java.awt.Color(245, 246, 250));


        javax.swing.JPanel painelInicial = criarPainelInicial();
        cardPanel.add(painelInicial, "INICIAL");


        cardPanel.add(criarPainelPlaceholder("Cadastrar Doador"), "CADASTRO_DOADOR");
        cardPanel.add(criarPainelPlaceholder("Consultar Doador"), "CONSULTA_DOADOR");
        cardPanel.add(criarPainelPlaceholder("Cadastrar Funcionário"), "CADASTRO_FUNCIONARIO");
        cardPanel.add(criarPainelPlaceholder("Agendamento de Doações"), "AGENDAMENTO");
        cardPanel.add(criarPainelPlaceholder("Triagem e Avaliação"), "TRIAGEM");
        cardPanel.add(criarPainelPlaceholder("Registro de Doação"), "REGISTRO_DOACAO");
        cardPanel.add(criarPainelPlaceholder("Histórico de Doações"), "HISTORICO_DOACAO");
        cardPanel.add(criarPainelPlaceholder("Busca Ativa de Doadores"), "BUSCA_ATIVA");
        cardPanel.add(criarPainelPlaceholder("Relatórios"), "RELATORIOS");

        add(cardPanel);
    }

    private void jMenuItemCadastroDoadorActionPerformed(java.awt.event.ActionEvent evt) {
        cardLayout.show(cardPanel, "CADASTRO_DOADOR");
    }

    private void jMenuItemConsultarDoadorActionPerformed(java.awt.event.ActionEvent evt) {
        cardLayout.show(cardPanel, "CONSULTA_DOADOR");
    }

    private void jMenuItemCadastroFuncionarioActionPerformed(java.awt.event.ActionEvent evt) {
        cardLayout.show(cardPanel, "CADASTRO_FUNCIONARIO");
    }

    private void jMenuItemAgendamentoActionPerformed(java.awt.event.ActionEvent evt) {
        cardLayout.show(cardPanel, "AGENDAMENTO");
    }

    private void jMenuItemTriagemActionPerformed(java.awt.event.ActionEvent evt) {
        cardLayout.show(cardPanel, "TRIAGEM");
    }

    private void jMenuItemRegistroDoacaoActionPerformed(java.awt.event.ActionEvent evt) {
        cardLayout.show(cardPanel, "REGISTRO_DOACAO");
    }

    private void jMenuItemHistoricoDoacaoActionPerformed(java.awt.event.ActionEvent evt) {
        cardLayout.show(cardPanel, "HISTORICO_DOACAO");
    }

    private void jMenuItemBuscaAtivaActionPerformed(java.awt.event.ActionEvent evt) {
        cardLayout.show(cardPanel, "BUSCA_ATIVA");
    }

    private void jMenuItemRelatoriosActionPerformed(java.awt.event.ActionEvent evt) {
        cardLayout.show(cardPanel, "RELATORIOS");
    }

    private void jMenuItemLogoutActionPerformed(java.awt.event.ActionEvent evt) {

        SessionContext.getInstance().limpar();
        this.dispose();

        LoginView.main(null);
    }

    private void configurarAparencia() {

        jMenuBar1.setBackground(new java.awt.Color(198, 40, 40));
        jMenuBar1.setForeground(java.awt.Color.BLACK);


        jMenuCadastro.setForeground(java.awt.Color.BLACK);
        jMenuDoações.setForeground(java.awt.Color.BLACK);
        jMenuRelatorio.setForeground(java.awt.Color.BLACK);
        jMenuSair.setForeground(java.awt.Color.BLACK);


        cardLayout.show(cardPanel, "INICIAL");
    }

    private javax.swing.JPanel criarPainelInicial() {
        javax.swing.JPanel painel = new javax.swing.JPanel();
        painel.setLayout(new java.awt.GridBagLayout());
        painel.setBackground(new java.awt.Color(245, 246, 250));

        javax.swing.JLabel lblTitulo = new javax.swing.JLabel("Bem-vindo ao Hemominas!");
        lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 24));
        lblTitulo.setForeground(new java.awt.Color(198, 40, 40));


        String primeiroNome = "Funcionário";
        String nomePessoa = SessionContext.getInstance().getNomePessoa();
        if (nomePessoa != null && !nomePessoa.isEmpty()) {
            String[] nomes = nomePessoa.split(" ");
            primeiroNome = nomes[0];
        }

        javax.swing.JLabel lblBemVindo = new javax.swing.JLabel("Olá, " + primeiroNome);
        lblBemVindo.setFont(new java.awt.Font("SansSerif", 0, 14));
        lblBemVindo.setForeground(new java.awt.Color(64, 64, 64));

        java.awt.GridBagConstraints gbc = new java.awt.GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new java.awt.Insets(20, 0, 0, 0);
        painel.add(lblTitulo, gbc);

        gbc.gridy = 1;
        gbc.insets = new java.awt.Insets(20, 0, 20, 0);
        painel.add(lblBemVindo, gbc);

        return painel;
    }

    private javax.swing.JPanel criarPainelPlaceholder(String titulo) {
        javax.swing.JPanel painel = new javax.swing.JPanel();
        painel.setLayout(new java.awt.GridBagLayout());
        painel.setBackground(new java.awt.Color(245, 246, 250));

        javax.swing.JLabel lblTitulo = new javax.swing.JLabel(titulo);
        lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 18));
        lblTitulo.setForeground(new java.awt.Color(198, 40, 40));

        javax.swing.JLabel lblMsg = new javax.swing.JLabel("Esta funcionalidade está em desenvolvimento.");
        lblMsg.setFont(new java.awt.Font("SansSerif", 0, 12));
        lblMsg.setForeground(new java.awt.Color(128, 128, 128));

        java.awt.GridBagConstraints gbc = new java.awt.GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new java.awt.Insets(20, 0, 0, 0);
        painel.add(lblTitulo, gbc);

        gbc.gridy = 1;
        gbc.insets = new java.awt.Insets(10, 0, 0, 0);
        painel.add(lblMsg, gbc);

        return painel;
    }


    public static void main(String args[]) {



        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(MenuView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MenuView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MenuView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MenuView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }



        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new MenuView().setVisible(true);
            }
        });
    }


    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenu jMenuCadastro;
    private javax.swing.JMenu jMenuDoações;
    private javax.swing.JMenu jMenuRelatorio;
    private javax.swing.JMenu jMenuSair;
    private javax.swing.JMenuItem jMenuItemAgendamento;
    private javax.swing.JMenuItem jMenuItemBuscaAtiva;
    private javax.swing.JMenuItem jMenuItemCadastroDoador;
    private javax.swing.JMenuItem jMenuItemCadastroFuncionario;
    private javax.swing.JMenuItem jMenuItemConsultarDoador;
    private javax.swing.JMenuItem jMenuItemHistoricoDoacao;
    private javax.swing.JMenuItem jMenuItemLogout;
    private javax.swing.JMenuItem jMenuItemRegistroDoacao;
    private javax.swing.JMenuItem jMenuItemRelatorios;
    private javax.swing.JMenuItem jMenuItemTriagem;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;

}
