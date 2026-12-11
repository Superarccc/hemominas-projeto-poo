
package br.vianna.hemominas.view;

import br.vianna.hemominas.controller.DoadorController;
import br.vianna.hemominas.controller.DoacaoController;
import br.vianna.hemominas.controller.ConquistasController;
import br.vianna.hemominas.model.Doacao;
import br.vianna.hemominas.model.domain.StatusDoacao;
import br.vianna.hemominas.model.domain.TipoPerfil;
import br.vianna.hemominas.model.user.Doador;
import br.vianna.hemominas.service.SessionContext;

import java.awt.CardLayout;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;


public class MenuDoadorView extends javax.swing.JFrame {

    private CardLayout cardLayout;
    private javax.swing.JPanel cardPanel;
    private DoadorController doadorController;
    private DoacaoController doacaoController;
    
    private JTable tabelaAgendamentos;
    private JTable tabelaHistorico;
    private JTable tabelaIndicacoes;

    private javax.swing.JPanel painelConquistas;
    private javax.swing.JPanel painelMeuPerfil;
    private javax.swing.JPanel painelAgendar;
    private javax.swing.JPanel painelAptidao;

    public MenuDoadorView() {
        try {
          
            if (SessionContext.getInstance().getTipoPerfil() != TipoPerfil.DOADOR) {
                throw new RuntimeException("Acesso restrito a doadores.");
            }
            
            this.doadorController = new DoadorController();
            this.doacaoController = new DoacaoController();
            
            initComponents();
            configurarAparencia();
        } catch (Exception ex) {
            throw new RuntimeException("Erro ao abrir menu do doador: " + ex.getMessage());
        }
    }

   
    @SuppressWarnings("unchecked")
    private void initComponents() {

        jMenuBar1 = new javax.swing.JMenuBar();
        jMenuPerfil = new javax.swing.JMenu();
        jMenuItemMeuPerfil = new javax.swing.JMenuItem();
        jMenuDoações = new javax.swing.JMenu();
        jMenuItemMeusAgendamentos = new javax.swing.JMenuItem();
        jMenuItemHistoricoDoacao = new javax.swing.JMenuItem();
        jSeparator1 = new javax.swing.JSeparator();
        jMenuItemBuscaAgendamento = new javax.swing.JMenuItem();
        jMenuConquistas = new javax.swing.JMenu();
        jMenuItemMinhasConquistas = new javax.swing.JMenuItem();
        jMenuSair = new javax.swing.JMenu();
        jMenuItemLogout = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Hemominas - Minha Conta");
        setSize(900, 650);
        setLocationRelativeTo(null);

        jMenuPerfil.setText("Perfil");
        jMenuPerfil.setFont(new java.awt.Font("SansSerif", 0, 11)); // NOI18N

        jMenuItemMeuPerfil.setText("Meu Perfil");
        jMenuItemMeuPerfil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemMeuPerfilActionPerformed(evt);
            }
        });
        jMenuPerfil.add(jMenuItemMeuPerfil);
        
        javax.swing.JMenuItem jMenuItemMeuCodigo = new javax.swing.JMenuItem("Meu Código de Convite");
        jMenuItemMeuCodigo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mostrarCodigoConvite();
            }
        });
        jMenuPerfil.add(jMenuItemMeuCodigo);
        
        jMenuBar1.add(jMenuPerfil);

        jMenuDoações.setText("Doações");
        jMenuDoações.setFont(new java.awt.Font("SansSerif", 0, 11)); // NOI18N

        jMenuItemMeusAgendamentos.setText("Meus Agendamentos");
        jMenuItemMeusAgendamentos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemMeusAgendamentosActionPerformed(evt);
            }
        });
        jMenuDoações.add(jMenuItemMeusAgendamentos);

        jMenuItemHistoricoDoacao.setText("Histórico de Doações");
        jMenuItemHistoricoDoacao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemHistoricoDoacaoActionPerformed(evt);
            }
        });
        jMenuDoações.add(jMenuItemHistoricoDoacao);

        jMenuDoações.add(jSeparator1);

        jMenuItemBuscaAgendamento.setText("Agendar Nova Doação");
        jMenuItemBuscaAgendamento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemBuscaAgendamentoActionPerformed(evt);
            }
        });
        jMenuDoações.add(jMenuItemBuscaAgendamento);
        
        javax.swing.JMenuItem jMenuItemMinhaAptidao = new javax.swing.JMenuItem("Minha Aptidão");
        jMenuItemMinhaAptidao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cardLayout.show(cardPanel, "APTIDAO");  
                javax.swing.SwingUtilities.invokeLater(new Runnable() {
                    public void run() {
                        mostrarMinhaAptidao();
                    }
                });
            }
        });
        jMenuDoações.add(jMenuItemMinhaAptidao);
        
        jMenuBar1.add(jMenuDoações);

        jMenuConquistas.setText("Conquistas");
        jMenuConquistas.setFont(new java.awt.Font("SansSerif", 0, 11));

        jMenuItemMinhasConquistas.setText("Minhas Conquistas");
        jMenuItemMinhasConquistas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemMinhasConquistasActionPerformed(evt);
            }
        });
        jMenuConquistas.add(jMenuItemMinhasConquistas);
        
        javax.swing.JMenuItem jMenuItemMinhasIndicacoes = new javax.swing.JMenuItem("Minhas Indicações");
        jMenuItemMinhasIndicacoes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cardLayout.show(cardPanel, "INDICACOES");
                javax.swing.SwingUtilities.invokeLater(new Runnable() {
                    public void run() {
                        mostrarMinhasIndicacoes();
                    }
                });
            }
        });
        jMenuConquistas.add(jMenuItemMinhasIndicacoes);
        
        javax.swing.JMenuItem jMenuItemMeuCartao = new javax.swing.JMenuItem("Meu Cartão");
        jMenuItemMeuCartao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cardLayout.show(cardPanel, "MEU_CARTAO"); 
                javax.swing.SwingUtilities.invokeLater(new Runnable() {
                    public void run() {
                        mostrarMeuCartao();
                    }
                });
            }
        });
        jMenuConquistas.add(jMenuItemMeuCartao);
        
        jMenuBar1.add(jMenuConquistas);

    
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

        painelMeuPerfil = criarPainelMeuPerfil();
        cardPanel.add(painelMeuPerfil, "MEU_PERFIL");
        
        cardPanel.add(criarPainelMeusAgendamentos(), "AGENDAMENTOS");
        cardPanel.add(criarPainelHistoricoDoador(), "HISTORICO");
        
        painelConquistas = criarPainelMinhasConquistas();
        cardPanel.add(painelConquistas, "CONQUISTAS");
        
        cardPanel.add(criarPainelMinhasIndicacoes(), "INDICACOES");
        cardPanel.add(criarPainelMeuCartao(), "MEU_CARTAO");
        
        painelAgendar = criarPainelAgendar();
        cardPanel.add(painelAgendar, "AGENDAR");
        
        painelAptidao = criarPainelAptidao();
        cardPanel.add(painelAptidao, "APTIDAO");

        add(cardPanel);
    }

    private void jMenuItemMeuPerfilActionPerformed(java.awt.event.ActionEvent evt) {
        cardLayout.show(cardPanel, "MEU_PERFIL"); 
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                mostrarMeuPerfil();
            }
        });
    }

    private void jMenuItemMeusAgendamentosActionPerformed(java.awt.event.ActionEvent evt) {
        
        cardLayout.show(cardPanel, "AGENDAMENTOS");
       
        mostrarMeusAgendamentos();
    }

    private void jMenuItemHistoricoDoacaoActionPerformed(java.awt.event.ActionEvent evt) {

        cardLayout.show(cardPanel, "HISTORICO");

        mostrarHistoricoDoador();
    }

    private void jMenuItemBuscaAgendamentoActionPerformed(java.awt.event.ActionEvent evt) {
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                atualizarResumoAptidaoAgendamento();
            }
        });
    }

    private void jMenuItemMinhasConquistasActionPerformed(java.awt.event.ActionEvent evt) {
        cardLayout.show(cardPanel, "CONQUISTAS"); 
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                mostrarMinhasConquistas();
            }
        });
    }

    private void jMenuItemLogoutActionPerformed(java.awt.event.ActionEvent evt) {
        SessionContext.getInstance().limpar();
        this.dispose();
   
        LoginView.main(null);
    }

    private void configurarAparencia() {
   
        jMenuBar1.setBackground(new java.awt.Color(198, 40, 40));
        jMenuBar1.setForeground(java.awt.Color.BLACK);

        jMenuPerfil.setForeground(java.awt.Color.BLACK);
        jMenuDoações.setForeground(java.awt.Color.BLACK);
        jMenuConquistas.setForeground(java.awt.Color.BLACK);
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


        String primeiroNome = "Doador";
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

   
    private javax.swing.JPanel criarPainelMeuPerfil() {
        javax.swing.JPanel painel = new javax.swing.JPanel(new java.awt.GridBagLayout());
        painel.setBackground(new java.awt.Color(245, 246, 250));

        javax.swing.JLabel lblTitulo = new javax.swing.JLabel("Meu Perfil");
        lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 18));
        lblTitulo.setForeground(new java.awt.Color(198, 40, 40));

        java.awt.GridBagConstraints gbc = new java.awt.GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new java.awt.Insets(10, 10, 10, 10);
        gbc.anchor = java.awt.GridBagConstraints.WEST;
        painel.add(lblTitulo, gbc);

        javax.swing.JLabel lblNome = new javax.swing.JLabel("Nome:");
        lblNome.setFont(new java.awt.Font("SansSerif", 1, 12));
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        painel.add(lblNome, gbc);

        javax.swing.JLabel lblNomeValor = new javax.swing.JLabel("-");
        lblNomeValor.setName("lblNomeValor");
        gbc.gridx = 1;
        painel.add(lblNomeValor, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        javax.swing.JLabel lblCpf = new javax.swing.JLabel("CPF:");
        lblCpf.setFont(new java.awt.Font("SansSerif", 1, 12));
        painel.add(lblCpf, gbc);

        javax.swing.JLabel lblCpfValor = new javax.swing.JLabel("-");
        lblCpfValor.setName("lblCpfValor");
        gbc.gridx = 1;
        painel.add(lblCpfValor, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        javax.swing.JLabel lblTipo = new javax.swing.JLabel("Tipo Sanguíneo:");
        lblTipo.setFont(new java.awt.Font("SansSerif", 1, 12));
        painel.add(lblTipo, gbc);

        javax.swing.JLabel lblTipoValor = new javax.swing.JLabel("-");
        lblTipoValor.setName("lblTipoValor");
        gbc.gridx = 1;
        painel.add(lblTipoValor, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        javax.swing.JLabel lblFatorRh = new javax.swing.JLabel("Fator RH:");
        lblFatorRh.setFont(new java.awt.Font("SansSerif", 1, 12));
        painel.add(lblFatorRh, gbc);

        javax.swing.JLabel lblFatorRhValor = new javax.swing.JLabel("-");
        lblFatorRhValor.setName("lblFatorRhValor");
        gbc.gridx = 1;
        painel.add(lblFatorRhValor, gbc);

        gbc.gridx = 0;
        gbc.gridy = 5;
        javax.swing.JLabel lblTelefone = new javax.swing.JLabel("Telefone:");
        lblTelefone.setFont(new java.awt.Font("SansSerif", 1, 12));
        painel.add(lblTelefone, gbc);

        javax.swing.JLabel lblTelefoneValor = new javax.swing.JLabel("-");
        lblTelefoneValor.setName("lblTelefoneValor");
        gbc.gridx = 1;
        painel.add(lblTelefoneValor, gbc);

        gbc.gridx = 0;
        gbc.gridy = 6;
        javax.swing.JLabel lblPeso = new javax.swing.JLabel("Peso:");
        lblPeso.setFont(new java.awt.Font("SansSerif", 1, 12));
        painel.add(lblPeso, gbc);

        javax.swing.JLabel lblPesoValor = new javax.swing.JLabel("-");
        lblPesoValor.setName("lblPesoValor");
        gbc.gridx = 1;
        painel.add(lblPesoValor, gbc);

        gbc.gridx = 0;
        gbc.gridy = 7;
        javax.swing.JLabel lblCodigo = new javax.swing.JLabel("Código de Convite:");
        lblCodigo.setFont(new java.awt.Font("SansSerif", 1, 12));
        painel.add(lblCodigo, gbc);

        javax.swing.JLabel lblCodigoValor = new javax.swing.JLabel("-");
        lblCodigoValor.setName("lblCodigoValor");
        gbc.gridx = 1;
        painel.add(lblCodigoValor, gbc);

        return painel;
    }

   
    private javax.swing.JPanel criarPainelMeusAgendamentos() {
        javax.swing.JPanel painel = new javax.swing.JPanel(new java.awt.BorderLayout());
        painel.setBackground(new java.awt.Color(245, 246, 250));

        javax.swing.JLabel lblTitulo = new javax.swing.JLabel("Meus Agendamentos");
        lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 18));
        lblTitulo.setForeground(new java.awt.Color(198, 40, 40));
        lblTitulo.setBorder(new javax.swing.border.EmptyBorder(10, 10, 10, 10));
        painel.add(lblTitulo, java.awt.BorderLayout.NORTH);

        String[] colunas = {"ID", "Data", "Unidade", "Status"};
        DefaultTableModel model = new DefaultTableModel(colunas, 0);
        tabelaAgendamentos = new JTable(model);
        tabelaAgendamentos.setName("tabelaAgendamentos");
        tabelaAgendamentos.setDefaultEditor(Object.class, null); 

        javax.swing.JScrollPane scrollPane = new javax.swing.JScrollPane(tabelaAgendamentos);
        painel.add(scrollPane, java.awt.BorderLayout.CENTER);

        return painel;
    }

  
    private void mostrarCodigoConvite() {
        try {
            Doador doador = doadorController.buscarMeuPerfil();
            if (doador != null) {
                StringBuilder mensagem = new StringBuilder();
                
                if (doador.getCodigoConvite() != null && !doador.getCodigoConvite().isEmpty()) {
                    mensagem.append("🎟️  SEU CÓDIGO DE CONVITE:\n");
                    mensagem.append(doador.getCodigoConvite());
                    mensagem.append("\n\nCompartilhe este código com seus amigos!\n\n");
                } else {
                    mensagem.append("Você ainda não tem um código de convite.\n\n");
                }
                
                if (doador.getIndicadoPor() != null) {
                    try {
                        Doador indicador = doador.getIndicadoPor();
                        if (indicador != null && indicador.getCodigoConvite() != null) {
                            mensagem.append("─────────────────────────────\n\n");
                            mensagem.append("💡 INDICADO POR:\n");
                            mensagem.append(indicador.getNome()).append("\n");
                            mensagem.append("Código: ").append(indicador.getCodigoConvite());
                        }
                    } catch (Exception e) {
                       
                    }
                }
                
                javax.swing.JOptionPane.showMessageDialog(this, mensagem.toString(), 
                    "Meu Código de Convite", 
                    javax.swing.JOptionPane.INFORMATION_MESSAGE);
            } else {
                javax.swing.JOptionPane.showMessageDialog(this, "Erro ao carregar dados do perfil.", 
                    "Erro", javax.swing.JOptionPane.WARNING_MESSAGE);
            }
        } catch (Exception ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage(), 
                "Erro", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
        Doador doador = doadorController.buscarMeuPerfil();
        if (doador != null) {
            // Encontrar o painel de perfil
            java.awt.Component[] componentes = cardPanel.getComponents();
            for (java.awt.Component comp : componentes) {
                if (comp instanceof javax.swing.JPanel) {
                    javax.swing.JPanel painel = (javax.swing.JPanel) comp;
                    
                    // Atualizar labels
                    atualizarLabelPerfil(painel, "lblNomeValor", doador.getNome());
                    atualizarLabelPerfil(painel, "lblCpfValor", doador.getCpf());
                    atualizarLabelPerfil(painel, "lblTipoValor", doador.getTipoSanguineo() != null ? doador.getTipoSanguineo().toString() : "N/A");
                    atualizarLabelPerfil(painel, "lblFatorRhValor", doador.getFatorRh() != null ? doador.getFatorRh().toString() : "N/A");
                    atualizarLabelPerfil(painel, "lblTelefoneValor", doador.getTelefone() != null ? doador.getTelefone() : "N/A");
                    atualizarLabelPerfil(painel, "lblPesoValor", String.format("%.1f kg", doador.getPeso()));
                }
            }
        }
    }

    /**
     */
    private void atualizarLabelPerfil(javax.swing.JPanel painel, String labelName, String valor) {
        for (java.awt.Component comp : painel.getComponents()) {
            if (comp instanceof javax.swing.JLabel) {
                javax.swing.JLabel label = (javax.swing.JLabel) comp;
                if (labelName.equals(label.getName())) {
                    label.setText(valor);
                    return;
                }
            }
        }
    }


    private void mostrarMeuPerfil() {
        try {
          
            int doadorId = SessionContext.getInstance().getPessoaId();
            
            DoadorController doadorCtrl = new DoadorController();
            Doador doador = doadorCtrl.buscarPorId(doadorId);
            
            if (doador == null) {
                return;
            }
        
            java.awt.Component[] componentes = cardPanel.getComponents();
            for (java.awt.Component comp : componentes) {
                if (comp instanceof javax.swing.JPanel) {
                    javax.swing.JPanel painel = (javax.swing.JPanel) comp;
                    atualizarLabelPerfil(painel, "lblNomeValor", doador.getNome());
                    atualizarLabelPerfil(painel, "lblCpfValor", doador.getCpf());
                    atualizarLabelPerfil(painel, "lblTipoValor", doador.getTipoSanguineo() != null ? doador.getTipoSanguineo().toString() : "N/A");
                    atualizarLabelPerfil(painel, "lblFatorRhValor", doador.getFatorRh() != null ? doador.getFatorRh().toString() : "N/A");
                    atualizarLabelPerfil(painel, "lblTelefoneValor", doador.getTelefone() != null ? doador.getTelefone() : "N/A");
                    atualizarLabelPerfil(painel, "lblPesoValor", doador.getPeso() + " kg");
                    atualizarLabelPerfil(painel, "lblCodigoValor", doador.getCodigoConvite() != null ? doador.getCodigoConvite() : "N/A");
                }
            }
        } catch (Exception ex) {
        }
    }


    private void mostrarMeusAgendamentos() {
        new Thread(() -> {
            try {
                List<Doacao> minhasDoacao = doacaoController.listarHistorico();
                
                javax.swing.SwingUtilities.invokeLater(() -> {
                    if (tabelaAgendamentos == null) {
                        return;
                    }

                    DefaultTableModel model = (DefaultTableModel) tabelaAgendamentos.getModel();
                    model.setRowCount(0);

                    int adicionadas = 0;
                    for (Doacao d : minhasDoacao) {
                        Object[] linha = {
                            d.getId(),
                            d.getDataAgendamento() != null ? d.getDataAgendamento() : "N/A",
                            d.getUnidade() != null ? d.getUnidade().getNome() : "N/A",
                            d.getStatus() != null ? d.getStatus().toString() : "N/A"
                        };
                        model.addRow(linha);
                        adicionadas++;
                    }
 
                    tabelaAgendamentos.revalidate();
                    tabelaAgendamentos.repaint();
                    cardPanel.revalidate();
                    cardPanel.repaint();
                });
                
            } catch (Exception ex) {
                javax.swing.SwingUtilities.invokeLater(() -> {
                    javax.swing.JOptionPane.showMessageDialog(null, "Erro ao carregar agendamentos: " + ex.getMessage(), 
                        "Erro", javax.swing.JOptionPane.ERROR_MESSAGE);
                });
            }
        }).start();
    }

    private javax.swing.JPanel criarPainelHistoricoDoador() {
        javax.swing.JPanel painel = new javax.swing.JPanel(new java.awt.BorderLayout());
        painel.setBackground(new java.awt.Color(245, 246, 250));

        javax.swing.JLabel lblTitulo = new javax.swing.JLabel("Histórico de Doações");
        lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 18));
        lblTitulo.setForeground(new java.awt.Color(198, 40, 40));
        lblTitulo.setBorder(new javax.swing.border.EmptyBorder(10, 10, 10, 10));
        painel.add(lblTitulo, java.awt.BorderLayout.NORTH);

        String[] colunas = {"ID", "Data Agendamento", "Status"};
        DefaultTableModel model = new DefaultTableModel(colunas, 0);
        tabelaHistorico = new JTable(model);
        tabelaHistorico.setName("tabelaHistorico"); 
        tabelaHistorico.setDefaultEditor(Object.class, null);

        javax.swing.JScrollPane scrollPane = new javax.swing.JScrollPane(tabelaHistorico);
        painel.add(scrollPane, java.awt.BorderLayout.CENTER);

        return painel;
    }

    private void mostrarHistoricoDoador() {
        new Thread(() -> {
            try {
                List<Doacao> doacoes = doacaoController.listarHistorico();
                javax.swing.SwingUtilities.invokeLater(() -> {
                    if (tabelaHistorico == null) {
                        return;
                    }

                    DefaultTableModel model = (DefaultTableModel) tabelaHistorico.getModel();
                    model.setRowCount(0);
                    
                    for (Doacao d : doacoes) {
                        Object[] linha = {
                            d.getId(),
                            d.getDataAgendamento() != null ? d.getDataAgendamento() : "N/A",
                            d.getStatus() != null ? d.getStatus().toString() : "N/A"
                        };
                        model.addRow(linha);
                    }
                    
                    tabelaHistorico.revalidate();
                    tabelaHistorico.repaint();
                    cardPanel.revalidate();
                    cardPanel.repaint();
                });
                
            } catch (Exception ex) {
                javax.swing.SwingUtilities.invokeLater(() -> {
                    javax.swing.JOptionPane.showMessageDialog(null, "Erro ao carregar histórico: " + ex.getMessage(), 
                        "Erro", javax.swing.JOptionPane.ERROR_MESSAGE);
                });
            }
        }).start();
    }

   
    private javax.swing.JPanel criarPainelAgendar() {
        javax.swing.JPanel painelPrincipal = new javax.swing.JPanel(new java.awt.BorderLayout());
        painelPrincipal.setBackground(new java.awt.Color(245, 246, 250));

        javax.swing.JPanel pnlAptidao = criarPainelResumoAptidao();
        painelPrincipal.add(pnlAptidao, java.awt.BorderLayout.NORTH);

        javax.swing.JPanel painel = new javax.swing.JPanel(new java.awt.GridBagLayout());
        painel.setBackground(new java.awt.Color(245, 246, 250));

        javax.swing.JLabel lblTitulo = new javax.swing.JLabel("Agendar Nova Doação");
        lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 18));
        lblTitulo.setForeground(new java.awt.Color(198, 40, 40));

        java.awt.GridBagConstraints gbc = new java.awt.GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new java.awt.Insets(10, 10, 10, 10);
        gbc.anchor = java.awt.GridBagConstraints.WEST;
        painel.add(lblTitulo, gbc);

        gbc.gridy = 1;
        gbc.gridwidth = 1;
        javax.swing.JLabel lblData = new javax.swing.JLabel("Data da Doação:");
        lblData.setFont(new java.awt.Font("SansSerif", 0, 12));
        painel.add(lblData, gbc);

        javax.swing.JTextField tfData = new javax.swing.JTextField(15);
        tfData.setName("tfData");
        tfData.setToolTipText("Formato: YYYY-MM-DD (ex: 2026-12-01)");
        gbc.gridx = 1;
        painel.add(tfData, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        javax.swing.JLabel lblUnidade = new javax.swing.JLabel("Unidade:");
        lblUnidade.setFont(new java.awt.Font("SansSerif", 0, 12));
        painel.add(lblUnidade, gbc);

        javax.swing.JComboBox<String> cbUnidade = new javax.swing.JComboBox<>();
        cbUnidade.setName("cbUnidade");
        cbUnidade.addItem("Hemominas — Juiz de Fora");
        cbUnidade.addItem("Unidade Central Hemominas");
        cbUnidade.addItem("Unidade Sul - Santo Agostinho");
        cbUnidade.addItem("Unidade Venda Nova");
        gbc.gridx = 1;
        painel.add(cbUnidade, gbc);

        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.insets = new java.awt.Insets(20, 10, 10, 10);
        javax.swing.JButton btnAgendar = new javax.swing.JButton("Agendar");
        btnAgendar.setBackground(new java.awt.Color(198, 40, 40));
        btnAgendar.setForeground(java.awt.Color.WHITE);
        btnAgendar.setFont(new java.awt.Font("SansSerif", 0, 12));
        btnAgendar.addActionListener(e -> agendarNovaDoacao(tfData, cbUnidade));
        painel.add(btnAgendar, gbc);

        gbc.gridy = 4;
        gbc.gridwidth = 2;
        javax.swing.JLabel lblMsg = new javax.swing.JLabel("");
        lblMsg.setName("lblMsg");
        lblMsg.setFont(new java.awt.Font("SansSerif", 0, 11));
        painel.add(lblMsg, gbc);

        painelPrincipal.add(painel, java.awt.BorderLayout.CENTER);
        return painelPrincipal;
    }

    private javax.swing.JPanel criarPainelResumoAptidao() {
        javax.swing.JPanel painel = new javax.swing.JPanel(new java.awt.BorderLayout());
        painel.setBackground(new java.awt.Color(255, 250, 240)); // Fundo bege claro
        painel.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(198, 40, 40), 2));
        painel.setPreferredSize(new java.awt.Dimension(0, 120));

        javax.swing.JPanel pnlConteudo = new javax.swing.JPanel();
        pnlConteudo.setLayout(new javax.swing.BoxLayout(pnlConteudo, javax.swing.BoxLayout.Y_AXIS));
        pnlConteudo.setBackground(new java.awt.Color(255, 250, 240));
        pnlConteudo.setBorder(new javax.swing.border.EmptyBorder(10, 15, 10, 15));

        javax.swing.JLabel lblStatus = new javax.swing.JLabel();
        lblStatus.setName("lblStatusResumo");
        lblStatus.setFont(new java.awt.Font("SansSerif", 1, 14));
        lblStatus.setAlignmentX(0.0f);
        pnlConteudo.add(lblStatus);

        pnlConteudo.add(javax.swing.Box.createVerticalStrut(5));

        javax.swing.JLabel lblDetalhes = new javax.swing.JLabel();
        lblDetalhes.setName("lblDetalhesResumo");
        lblDetalhes.setFont(new java.awt.Font("SansSerif", 0, 12));
        lblDetalhes.setAlignmentX(0.0f);
        pnlConteudo.add(lblDetalhes);

        javax.swing.JLabel lblDoacoes = new javax.swing.JLabel();
        lblDoacoes.setName("lblDoacoesResumo");
        lblDoacoes.setFont(new java.awt.Font("SansSerif", 0, 12));
        lblDoacoes.setAlignmentX(0.0f);
        pnlConteudo.add(lblDoacoes);

        painel.add(pnlConteudo, java.awt.BorderLayout.CENTER);


        labelsAptidaoResumo.put("status", lblStatus);
        labelsAptidaoResumo.put("detalhes", lblDetalhes);
        labelsAptidaoResumo.put("doacoes", lblDoacoes);

        return painel;
    }

    private void agendarNovaDoacao(javax.swing.JTextField tfData, javax.swing.JComboBox<String> cbUnidade) {
        try {
            String data = tfData.getText().trim();
            String unidadeNome = (String) cbUnidade.getSelectedItem();

            if (data.isEmpty()) {
                mostrarMensagemAgendar("Preencha a data!", false);
                return;
            }

            java.time.LocalDate dataAgendamento = java.time.LocalDate.parse(data);

            if (dataAgendamento.isBefore(java.time.LocalDate.now())) {
                mostrarMensagemAgendar("Data não pode ser no passado!", false);
                return;
            }

            Doador doadorAtual = doadorController.buscarMeuPerfil();
            if (doadorAtual == null) {
                mostrarMensagemAgendar("Erro: Doador não encontrado", false);
                return;
            }

            br.vianna.hemominas.service.AptidaoService aptidaoService = 
                new br.vianna.hemominas.service.AptidaoService();

            java.time.LocalDate proximaDataElegivel = aptidaoService.getProximaDataElegivel(doadorAtual);
            
            if (dataAgendamento.isBefore(proximaDataElegivel)) {
                java.time.format.DateTimeFormatter formatter = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");
                mostrarMensagemAgendar(
                    "Data inválida! Você só poderá agendar a partir de " + proximaDataElegivel.format(formatter),
                    false
                );
                return;
            }

            int doacoesAnoAtual = aptidaoService.getDoacoesAnoAtual(doadorAtual.getId());
            int limiteAnual = aptidaoService.getLimiteAnual(doadorAtual);
            
            if (doacoesAnoAtual >= limiteAnual) {
                mostrarMensagemAgendar(
                    "Você atingiu o limite anual de " + limiteAnual + " doações!",
                    false
                );
                return;
            }

            int unidadeId = buscarUnidadeId(unidadeNome);
            if (unidadeId == 0) {
                mostrarMensagemAgendar("Unidade não encontrada!", false);
                return;
            }

            Doacao novaDoacao = new Doacao(
                0,
                dataAgendamento,
                br.vianna.hemominas.model.domain.StatusDoacao.AGENDADA,
                null
            );
            
            novaDoacao.setDoador(doadorAtual);
            novaDoacao.setUnidade(new br.vianna.hemominas.model.Unidade(unidadeId, unidadeNome, ""));

            br.vianna.hemominas.dao.impl.DoacaoDAO doacaoDAO = new br.vianna.hemominas.dao.impl.DoacaoDAO();
            doacaoDAO.inserir(novaDoacao);

            mostrarMensagemAgendar("Doacao agendada com sucesso para " + data + "!", true);
            tfData.setText("");

            mostrarMeusAgendamentos();

        } catch (java.time.format.DateTimeParseException ex) {
            mostrarMensagemAgendar("Data inválida! Use formato YYYY-MM-DD", false);
        } catch (Exception ex) {
            mostrarMensagemAgendar("Erro: " + ex.getMessage(), false);
        }
    }


    private int buscarUnidadeId(String unidadeNome) {
        try {
            br.vianna.hemominas.dao.impl.UnidadeDAO unidadeDAO = new br.vianna.hemominas.dao.impl.UnidadeDAO();
            java.util.List<br.vianna.hemominas.model.Unidade> unidades = unidadeDAO.listar();
            for (br.vianna.hemominas.model.Unidade u : unidades) {
                if (u.getNome().equals(unidadeNome)) {
                    return u.getId();
                }
            }
        } catch (java.sql.SQLException e) {
        }
        return 0;
    }

    private void mostrarMensagemAgendar(String mensagem, boolean sucesso) {
        java.awt.Component[] componentes = cardPanel.getComponents();
        for (java.awt.Component comp : componentes) {
            if (comp instanceof javax.swing.JPanel) {
                javax.swing.JPanel painel = (javax.swing.JPanel) comp;
                for (java.awt.Component subComp : painel.getComponents()) {
                    if (subComp instanceof javax.swing.JLabel) {
                        javax.swing.JLabel label = (javax.swing.JLabel) subComp;
                        if ("lblMsg".equals(label.getName())) {
                            label.setText(mensagem);
                            label.setForeground(sucesso ? java.awt.Color.GREEN : java.awt.Color.RED);
                            return;
                        }
                    }
                }
            }
        }
    }

 
    private javax.swing.JPanel criarPainelMinhasConquistas() {
        javax.swing.JPanel painel = new javax.swing.JPanel(new java.awt.BorderLayout());
        painel.setBackground(new java.awt.Color(245, 246, 250));

        javax.swing.JLabel lblTitulo = new javax.swing.JLabel("Minhas Conquistas");
        lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 18));
        lblTitulo.setForeground(new java.awt.Color(198, 40, 40));
        lblTitulo.setBorder(new javax.swing.border.EmptyBorder(10, 10, 10, 10));
        painel.add(lblTitulo, java.awt.BorderLayout.NORTH);

        javax.swing.JPanel pnlConteudo = new javax.swing.JPanel(new java.awt.GridBagLayout());
        pnlConteudo.setBackground(new java.awt.Color(245, 246, 250));
        
        java.awt.GridBagConstraints gbc = new java.awt.GridBagConstraints();
        gbc.insets = new java.awt.Insets(10, 10, 10, 10);

        javax.swing.JLabel lblMensagem = new javax.swing.JLabel("Carregando suas conquistas...");
        lblMensagem.setName("lblConquistasMsg");
        lblMensagem.setFont(new java.awt.Font("SansSerif", 0, 12));
        gbc.gridy = 0;
        pnlConteudo.add(lblMensagem, gbc);

        painel.add(pnlConteudo, java.awt.BorderLayout.CENTER);

        return painel;
    }

    private void mostrarMinhasConquistas() {
        new Thread(() -> {
            try {
                ConquistasController conquistasCtrl = new ConquistasController();
                java.util.List<br.vianna.hemominas.model.Conquista> conquistas = 
                    conquistasCtrl.listarMinhasConquistas();

                javax.swing.SwingUtilities.invokeLater(() -> {
                    if (painelConquistas == null) {
                        return;
                    }

                    painelConquistas.removeAll();

                    javax.swing.JLabel lblTitulo = new javax.swing.JLabel("Minhas Conquistas");
                    lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 18));
                    lblTitulo.setForeground(new java.awt.Color(198, 40, 40));
                    lblTitulo.setBorder(new javax.swing.border.EmptyBorder(10, 10, 10, 10));
                    painelConquistas.add(lblTitulo, java.awt.BorderLayout.NORTH);

                    javax.swing.JPanel pnlConteudo = new javax.swing.JPanel();
                    pnlConteudo.setLayout(new javax.swing.BoxLayout(pnlConteudo, javax.swing.BoxLayout.Y_AXIS));
                    pnlConteudo.setBackground(new java.awt.Color(245, 246, 250));
                    pnlConteudo.setBorder(new javax.swing.border.EmptyBorder(10, 20, 10, 20));

                    try {
                        Doador doadorAtual = doadorController.buscarMeuPerfil();
                        if (doadorAtual != null && doadorAtual.getIndicadoPor() != null) {
                            javax.swing.JPanel pnlIndicacao = criarPainelIndicacao(doadorAtual);
                            pnlConteudo.add(pnlIndicacao);
                            pnlConteudo.add(javax.swing.Box.createVerticalStrut(10));
                        }
                    } catch (Exception e) {
                    }

                    if (conquistas.isEmpty()) {
                        javax.swing.JLabel lblVazio = new javax.swing.JLabel("Você ainda não desbloqueou conquistas. Complete suas doações!");
                        lblVazio.setForeground(java.awt.Color.GRAY);
                        lblVazio.setFont(new java.awt.Font("SansSerif", 0, 12));
                        lblVazio.setAlignmentX(javax.swing.JComponent.CENTER_ALIGNMENT);
                        pnlConteudo.add(lblVazio);
                    } else {
                        
                        for (br.vianna.hemominas.model.Conquista c : conquistas) {
                            javax.swing.JPanel pnlConquista = criarPainelConquista(c);
                            pnlConteudo.add(pnlConquista);
                            pnlConteudo.add(javax.swing.Box.createVerticalStrut(10));
                        }
                    }

                    pnlConteudo.add(javax.swing.Box.createVerticalGlue());

                    javax.swing.JScrollPane scrollPane = new javax.swing.JScrollPane(pnlConteudo);
                    scrollPane.setBackground(new java.awt.Color(245, 246, 250));
                    scrollPane.getVerticalScrollBar().setUnitIncrement(16);
                    painelConquistas.add(scrollPane, java.awt.BorderLayout.CENTER);

                    painelConquistas.revalidate();
                    painelConquistas.repaint();
                    cardPanel.revalidate();
                    cardPanel.repaint();
                });

            } catch (Exception ex) {
            }
        }).start();
    }


    private javax.swing.JPanel criarPainelIndicacao(Doador doador) {
        javax.swing.JPanel painel = new javax.swing.JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 20, 15));
        painel.setBackground(new java.awt.Color(230, 245, 255));
        painel.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 102, 204), 2));
        
        javax.swing.JLabel lblIcone = new javax.swing.JLabel("[GIFT]");
        lblIcone.setFont(new java.awt.Font("SansSerif", 0, 32));
        painel.add(lblIcone);
        
        javax.swing.JPanel pnlTexto = new javax.swing.JPanel();
        pnlTexto.setLayout(new javax.swing.BoxLayout(pnlTexto, javax.swing.BoxLayout.Y_AXIS));
        pnlTexto.setBackground(new java.awt.Color(230, 245, 255));
        
        javax.swing.JLabel lblTitulo = new javax.swing.JLabel("[PARTY] Voce foi indicado por:");
        lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 12));
        lblTitulo.setForeground(new java.awt.Color(0, 102, 204));
        
        javax.swing.JLabel lblNome = new javax.swing.JLabel(doador.getIndicadoPor().getNome());
        lblNome.setFont(new java.awt.Font("SansSerif", 1, 14));
        lblNome.setForeground(new java.awt.Color(0, 51, 102));
        
        javax.swing.JLabel lblCodigo = new javax.swing.JLabel(
            "Código: " + doador.getIndicadoPor().getCodigoConvite());
        lblCodigo.setFont(new java.awt.Font("SansSerif", 0, 11));
        lblCodigo.setForeground(new java.awt.Color(50, 50, 50));
        
        pnlTexto.add(lblTitulo);
        pnlTexto.add(javax.swing.Box.createVerticalStrut(3));
        pnlTexto.add(lblNome);
        pnlTexto.add(javax.swing.Box.createVerticalStrut(2));
        pnlTexto.add(lblCodigo);
        
        painel.add(pnlTexto);
        painel.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 100));
        
        return painel;
    }

 
    private javax.swing.JPanel criarPainelConquista(br.vianna.hemominas.model.Conquista conquista) {
        javax.swing.JPanel painel = new javax.swing.JPanel(new java.awt.BorderLayout(15, 15));
        painel.setBackground(new java.awt.Color(255, 255, 255));
        painel.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(200, 200, 200), 1));
        painel.setBorder(new javax.swing.border.CompoundBorder(
            new javax.swing.border.LineBorder(new java.awt.Color(200, 200, 200), 1),
            new javax.swing.border.EmptyBorder(10, 10, 10, 10)
        ));

        javax.swing.JPanel pnlIcone = new javax.swing.JPanel(new java.awt.BorderLayout());
        pnlIcone.setBackground(new java.awt.Color(255, 255, 255));
        pnlIcone.setPreferredSize(new java.awt.Dimension(100, 100));
        
        String caminhoIcone = conquista.obterCaminhoIcone();
        java.net.URL iconURL = null;
        
        try {
  
            iconURL = MenuDoadorView.class.getResource(caminhoIcone);
            
            if (iconURL == null) {
   
                iconURL = Thread.currentThread().getContextClassLoader().getResource(caminhoIcone);
            }
            
            if (iconURL != null) {
                javax.swing.ImageIcon icon = new javax.swing.ImageIcon(iconURL);
    
                java.awt.Image scaledImage = icon.getImage().getScaledInstance(100, 100, java.awt.Image.SCALE_SMOOTH);
                icon = new javax.swing.ImageIcon(scaledImage);
                javax.swing.JLabel lblIcone = new javax.swing.JLabel(icon);
                lblIcone.setHorizontalAlignment(javax.swing.JLabel.CENTER);
                lblIcone.setVerticalAlignment(javax.swing.JLabel.CENTER);
                pnlIcone.add(lblIcone, java.awt.BorderLayout.CENTER);
            } else {

                javax.swing.JLabel lblIcone = new javax.swing.JLabel("[TROPHY]");
                lblIcone.setFont(new java.awt.Font("SansSerif", 0, 48));
                lblIcone.setHorizontalAlignment(javax.swing.JLabel.CENTER);
                lblIcone.setVerticalAlignment(javax.swing.JLabel.CENTER);
                pnlIcone.add(lblIcone, java.awt.BorderLayout.CENTER);
            }
        } catch (Exception e) {
        }
        
        painel.add(pnlIcone, java.awt.BorderLayout.WEST);
        
 
        javax.swing.JPanel pnlTexto = new javax.swing.JPanel();
        pnlTexto.setLayout(new javax.swing.BoxLayout(pnlTexto, javax.swing.BoxLayout.Y_AXIS));
        pnlTexto.setBackground(new java.awt.Color(255, 255, 255));
        
        javax.swing.JLabel lblNome = new javax.swing.JLabel(conquista.getNome());
        lblNome.setFont(new java.awt.Font("SansSerif", 1, 14));
        lblNome.setForeground(new java.awt.Color(198, 40, 40));
        lblNome.setAlignmentX(javax.swing.JComponent.LEFT_ALIGNMENT);
        
        javax.swing.JLabel lblRequisito = new javax.swing.JLabel("Requisito: " + conquista.getRequisitoDoacoes() + " doação(ões)");
        lblRequisito.setFont(new java.awt.Font("SansSerif", 0, 11));
        lblRequisito.setForeground(new java.awt.Color(100, 100, 100));
        lblRequisito.setAlignmentX(javax.swing.JComponent.LEFT_ALIGNMENT);
        
        javax.swing.JLabel lblDescricao = new javax.swing.JLabel("<html>" + conquista.getDescricao() + "</html>");
        lblDescricao.setFont(new java.awt.Font("SansSerif", 0, 11));
        lblDescricao.setForeground(new java.awt.Color(100, 100, 100));
        lblDescricao.setAlignmentX(javax.swing.JComponent.LEFT_ALIGNMENT);
        lblDescricao.setPreferredSize(new java.awt.Dimension(250, 40));
        
        pnlTexto.add(lblNome);
        pnlTexto.add(javax.swing.Box.createVerticalStrut(3));
        pnlTexto.add(lblRequisito);
        pnlTexto.add(javax.swing.Box.createVerticalStrut(5));
        pnlTexto.add(lblDescricao);
        
        painel.add(pnlTexto, java.awt.BorderLayout.CENTER);
        painel.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 120));
        
        return painel;
    }

   
    private javax.swing.JPanel criarPainelMinhasIndicacoes() {
        javax.swing.JPanel painel = new javax.swing.JPanel(new java.awt.BorderLayout());
        painel.setBackground(new java.awt.Color(245, 246, 250));

 
        javax.swing.JLabel lblTitulo = new javax.swing.JLabel("Minhas Indicações");
        lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 18));
        lblTitulo.setForeground(new java.awt.Color(198, 40, 40));
        lblTitulo.setBorder(new javax.swing.border.EmptyBorder(10, 10, 10, 10));
        painel.add(lblTitulo, java.awt.BorderLayout.NORTH);

        javax.swing.JPanel pnlCentral = new javax.swing.JPanel(new java.awt.BorderLayout());
        pnlCentral.setBackground(new java.awt.Color(245, 246, 250));


        javax.swing.JPanel pnlStats = new javax.swing.JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 30, 10));
        pnlStats.setBackground(new java.awt.Color(245, 246, 250));

        javax.swing.JLabel lblTotalIndicados = new javax.swing.JLabel("Pessoas indicadas: ");
        lblTotalIndicados.setFont(new java.awt.Font("SansSerif", 0, 12));
        
        javax.swing.JLabel lblTotalIndicadosValor = new javax.swing.JLabel("0");
        lblTotalIndicadosValor.setName("lblTotalIndicados");
        lblTotalIndicadosValor.setFont(new java.awt.Font("SansSerif", 1, 14));
        lblTotalIndicadosValor.setForeground(new java.awt.Color(198, 40, 40));

        pnlStats.add(lblTotalIndicados);
        pnlStats.add(lblTotalIndicadosValor);

        javax.swing.JLabel lblConversoes = new javax.swing.JLabel("Doações convertidas: ");
        lblConversoes.setFont(new java.awt.Font("SansSerif", 0, 12));
        
        javax.swing.JLabel lblConversoeValor = new javax.swing.JLabel("0");
        lblConversoeValor.setName("lblConversoes");
        lblConversoeValor.setFont(new java.awt.Font("SansSerif", 1, 14));
        lblConversoeValor.setForeground(new java.awt.Color(198, 40, 40));

        pnlStats.add(lblConversoes);
        pnlStats.add(lblConversoeValor);

        pnlCentral.add(pnlStats, java.awt.BorderLayout.NORTH);

  
        String[] colunas = {"Doador Indicado", "Data Cadastro", "Situação"};
        DefaultTableModel model = new DefaultTableModel(colunas, 0);
        tabelaIndicacoes = new JTable(model);
        tabelaIndicacoes.setDefaultEditor(Object.class, null);
        tabelaIndicacoes.setName("tabelaIndicacoes");

        javax.swing.JScrollPane scrollPane = new javax.swing.JScrollPane(tabelaIndicacoes);
        pnlCentral.add(scrollPane, java.awt.BorderLayout.CENTER);

        painel.add(pnlCentral, java.awt.BorderLayout.CENTER);

        return painel;
    }

    private void mostrarMinhasIndicacoes() {
        new Thread(() -> {
            try {
                int doadorId = SessionContext.getInstance().getPessoaId();
                DoadorController doadorCtrl = new DoadorController();
                
                java.util.List<Doador> indicados = doadorCtrl.buscarIndicadosPor(doadorId);
                
                if (indicados == null) {
                    return;
                }

                class IndicacaoDTO {
                    String nome;
                    Object dataCadastro;
                    String situacao;
                    IndicacaoDTO(String n, Object d, String s) {
                        nome = n; dataCadastro = d; situacao = s;
                    }
                }
                
                java.util.List<IndicacaoDTO> dadosProcessados = new java.util.ArrayList<>();
                int totalConversoes = 0;
                
                for (Doador d : indicados) {
                    List<Doacao> doacoes = doacaoController.listarPorDoador(d.getId());
                    String situacao = "Aguardando primeira doação";
                    
                    if (!doacoes.isEmpty()) {
                        for (Doacao doacao : doacoes) {
                            if ("CONCLUIDA".equals(doacao.getStatus().toString())) {
                                situacao = "Doação concluída";
                                totalConversoes++;
                                break;
                            }
                        }
                    }
                    
                    dadosProcessados.add(new IndicacaoDTO(d.getNome(), d.getDataCadastro(), situacao));
                }


                javax.swing.SwingUtilities.invokeLater(() -> {
                    if (tabelaIndicacoes == null) {
                        return;
                    }

                    DefaultTableModel model = (DefaultTableModel) tabelaIndicacoes.getModel();
                    model.setRowCount(0);
                    
                    for (IndicacaoDTO dto : dadosProcessados) {
                        Object[] linha = {
                            dto.nome,
                            dto.dataCadastro != null ? dto.dataCadastro : "N/A",
                            dto.situacao
                        };
                        model.addRow(linha);
                    }
                    atualizarEstatisticas((javax.swing.JPanel) tabelaIndicacoes.getParent().getParent(), indicados);
                    tabelaIndicacoes.revalidate();
                    tabelaIndicacoes.repaint();
                    cardPanel.revalidate();
                    cardPanel.repaint();
                });
                
            } catch (Exception ex) {
            }
        }).start();
    }

  
    private void encontrarComponentesRecursivamente(java.awt.Component comp,
                                                    java.util.List<JTable> tabelas,
                                                    java.util.List<javax.swing.JLabel> labels) {
        if (comp instanceof JTable) {
            tabelas.add((JTable) comp);
        } else if (comp instanceof javax.swing.JLabel) {
            labels.add((javax.swing.JLabel) comp);
        }

        if (comp instanceof java.awt.Container) {
            java.awt.Container container = (java.awt.Container) comp;
            for (java.awt.Component child : container.getComponents()) {
                encontrarComponentesRecursivamente(child, tabelas, labels);
            }
        }
    }

    private void atualizarEstatisticas(javax.swing.JPanel painel, java.util.List<Doador> indicados) {
    int totalConversoes = 0;

    for (Doador d : indicados) {
        try {
            List<Doacao> doacoes = doacaoController.listarPorDoador(d.getId());

            for (Doacao doacao : doacoes) {
                if (doacao.getStatus() == StatusDoacao.CONCLUIDA) {
                    totalConversoes++;
                    break;
                }
            }
        } catch (Exception e) {
            System.err.println("Erro ao atualizar estatísticas: " + e.getMessage());
        }
    }

    atualizarLabelsIndicacao(painel, indicados.size(), totalConversoes);
}

    private void atualizarLabelsIndicacao(
            java.awt.Container container,
            int totalIndicados,
            int totalConversoes) {

        for (java.awt.Component comp : container.getComponents()) {
            if (comp instanceof javax.swing.JLabel) {
                javax.swing.JLabel label = (javax.swing.JLabel) comp;

                if ("lblTotalIndicados".equals(label.getName())) {
                    label.setText(String.valueOf(totalIndicados));
                } else if ("lblConversoes".equals(label.getName())) {
                    label.setText(String.valueOf(totalConversoes));
                }
            }

            if (comp instanceof java.awt.Container) {
                atualizarLabelsIndicacao(
                    (java.awt.Container) comp,
                    totalIndicados,
                    totalConversoes
                );
            }
        }
    }

   
    private javax.swing.JPanel criarPainelMeuCartao() {
        javax.swing.JPanel painel = new javax.swing.JPanel(new java.awt.BorderLayout());
        painel.setBackground(new java.awt.Color(245, 246, 250));

        javax.swing.JLabel lblTitulo = new javax.swing.JLabel("Meu Cartão");
        lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 18));
        lblTitulo.setForeground(new java.awt.Color(198, 40, 40));
        lblTitulo.setBorder(new javax.swing.border.EmptyBorder(10, 10, 10, 10));
        painel.add(lblTitulo, java.awt.BorderLayout.NORTH);

        javax.swing.JPanel pnlCentral = new javax.swing.JPanel(new java.awt.BorderLayout());
        pnlCentral.setBackground(new java.awt.Color(245, 246, 250));
        
        javax.swing.JLabel lblCartao = new javax.swing.JLabel();
        lblCartao.setName("lblCartaoPreview");
        lblCartao.setHorizontalAlignment(javax.swing.JLabel.CENTER);
        lblCartao.setBackground(new java.awt.Color(245, 246, 250));
        pnlCentral.add(lblCartao, java.awt.BorderLayout.CENTER);

        javax.swing.JPanel pnlBotoes = new javax.swing.JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 10, 10));
        pnlBotoes.setBackground(new java.awt.Color(245, 246, 250));
        
        javax.swing.JButton btnSalvar = new javax.swing.JButton("Salvar como PNG");
        btnSalvar.setBackground(new java.awt.Color(198, 40, 40));
        btnSalvar.setForeground(java.awt.Color.WHITE);
        btnSalvar.setFont(new java.awt.Font("SansSerif", 0, 12));
        btnSalvar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                salvarCartaoComoPNG();
            }
        });
        pnlBotoes.add(btnSalvar);
        
        pnlCentral.add(pnlBotoes, java.awt.BorderLayout.SOUTH);
        painel.add(pnlCentral, java.awt.BorderLayout.CENTER);

        return painel;
    }

    private void mostrarMeuCartao() {
        try {
            Doador doadorAtual = doadorController.buscarMeuPerfil();
            if (doadorAtual == null) {
                return;
            }

            br.vianna.hemominas.service.CartaoConquistasService cartaoService = 
                new br.vianna.hemominas.service.CartaoConquistasService();
            
            java.awt.image.BufferedImage imagemCartao = cartaoService.renderizarCartao(doadorAtual);

            java.awt.Component[] componentes = cardPanel.getComponents();
            for (java.awt.Component comp : componentes) {
                if (comp instanceof javax.swing.JPanel) {
                    javax.swing.JPanel painel = (javax.swing.JPanel) comp;
                    for (java.awt.Component subComp : painel.getComponents()) {
                        if (subComp instanceof javax.swing.JLabel) {
                            javax.swing.JLabel label = (javax.swing.JLabel) subComp;
                            if ("lblCartaoPreview".equals(label.getName())) {
                                javax.swing.ImageIcon icon = new javax.swing.ImageIcon(imagemCartao);
                                label.setIcon(icon);
                                painel.revalidate();
                                painel.repaint();
                                return;
                            }
                        }
                    }
                }
            }

        } catch (Exception ex) {
        }
    }

 
    private void salvarCartaoComoPNG() {
        try {
            Doador doadorAtual = doadorController.buscarMeuPerfil();
            if (doadorAtual == null) {
                javax.swing.JOptionPane.showMessageDialog(this, "Erro: Doador não encontrado");
                return;
            }

            br.vianna.hemominas.service.CartaoConquistasService cartaoService = 
                new br.vianna.hemominas.service.CartaoConquistasService();
            
            java.awt.image.BufferedImage imagemCartao = cartaoService.renderizarCartao(doadorAtual);
            

            javax.swing.JFileChooser fc = new javax.swing.JFileChooser();
            fc.setDialogTitle("Salvar Cartão de Conquistas");
            fc.setSelectedFile(new java.io.File(doadorAtual.getNome() + "_CartaoConquistas.png"));
            
            int returnVal = fc.showSaveDialog(this);
            if (returnVal == javax.swing.JFileChooser.APPROVE_OPTION) {
                java.io.File arquivo = fc.getSelectedFile();
                
                String caminhoArquivo = arquivo.getAbsolutePath();
                if (!caminhoArquivo.toLowerCase().endsWith(".png")) {
                    caminhoArquivo += ".png";
                }
                
                boolean sucesso = cartaoService.salvarComoPNG(imagemCartao, caminhoArquivo);
                
                if (sucesso) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Cartão salvo com sucesso em:\n" + caminhoArquivo);
                } else {
                    javax.swing.JOptionPane.showMessageDialog(this, "Erro ao salvar cartão", "Erro", javax.swing.JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (Exception ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage(), "Erro", javax.swing.JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private java.util.Map<String, javax.swing.JLabel> labelsAptidao = new java.util.HashMap<>();
    private java.util.Map<String, javax.swing.JLabel> labelsAptidaoResumo = new java.util.HashMap<>();

    private JTable encontrarPrimeiraTabela(java.awt.Component comp) {
        if (comp instanceof JTable) {
            return (JTable) comp;
        }
        
        if (comp instanceof java.awt.Container) {
            java.awt.Container container = (java.awt.Container) comp;
            for (java.awt.Component child : container.getComponents()) {
                JTable resultado = encontrarPrimeiraTabela(child);
                if (resultado != null) {
                    return resultado;
                }
            }
        }
        
        return null;
    }

   
    private javax.swing.JPanel criarPainelAptidao() {
        javax.swing.JPanel painel = new javax.swing.JPanel(new java.awt.BorderLayout());
        painel.setBackground(new java.awt.Color(245, 246, 250));

   
        javax.swing.JLabel lblTitulo = new javax.swing.JLabel("Minha Aptidão");
        lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 18));
        lblTitulo.setForeground(new java.awt.Color(198, 40, 40));
        lblTitulo.setBorder(new javax.swing.border.EmptyBorder(10, 10, 10, 10));
        painel.add(lblTitulo, java.awt.BorderLayout.NORTH);

        javax.swing.JPanel pnlCentral = new javax.swing.JPanel();
        pnlCentral.setLayout(new javax.swing.BoxLayout(pnlCentral, javax.swing.BoxLayout.Y_AXIS));
        pnlCentral.setBackground(new java.awt.Color(245, 246, 250));
        pnlCentral.setBorder(new javax.swing.border.EmptyBorder(20, 20, 20, 20));

  
        javax.swing.JLabel lblStatus = new javax.swing.JLabel();
        lblStatus.setFont(new java.awt.Font("SansSerif", 1, 16));
        lblStatus.setAlignmentX(0.0f);
        pnlCentral.add(lblStatus);
        labelsAptidao.put("status", lblStatus);
        pnlCentral.add(javax.swing.Box.createVerticalStrut(15));

        javax.swing.JLabel lblProximaData = new javax.swing.JLabel();
        lblProximaData.setFont(new java.awt.Font("SansSerif", 0, 14));
        lblProximaData.setAlignmentX(0.0f);
        pnlCentral.add(lblProximaData);
        labelsAptidao.put("proximaData", lblProximaData);
        pnlCentral.add(javax.swing.Box.createVerticalStrut(10));

        javax.swing.JLabel lblDiasFaltando = new javax.swing.JLabel();
        lblDiasFaltando.setFont(new java.awt.Font("SansSerif", 0, 14));
        lblDiasFaltando.setAlignmentX(0.0f);
        pnlCentral.add(lblDiasFaltando);
        labelsAptidao.put("diasFaltando", lblDiasFaltando);
        pnlCentral.add(javax.swing.Box.createVerticalStrut(10));

        javax.swing.JLabel lblDoacoesAno = new javax.swing.JLabel();
        lblDoacoesAno.setFont(new java.awt.Font("SansSerif", 0, 14));
        lblDoacoesAno.setAlignmentX(0.0f);
        pnlCentral.add(lblDoacoesAno);
        labelsAptidao.put("doacoesAno", lblDoacoesAno);
        pnlCentral.add(javax.swing.Box.createVerticalStrut(10));

        javax.swing.JLabel lblIntervalo = new javax.swing.JLabel();
        lblIntervalo.setFont(new java.awt.Font("SansSerif", 0, 14));
        lblIntervalo.setAlignmentX(0.0f);
        pnlCentral.add(lblIntervalo);
        labelsAptidao.put("intervalo", lblIntervalo);
        pnlCentral.add(javax.swing.Box.createVerticalStrut(10));

        javax.swing.JLabel lblLimite = new javax.swing.JLabel();
        lblLimite.setFont(new java.awt.Font("SansSerif", 0, 14));
        lblLimite.setAlignmentX(0.0f);
        pnlCentral.add(lblLimite);
        labelsAptidao.put("limite", lblLimite);
        pnlCentral.add(javax.swing.Box.createVerticalStrut(20));

        javax.swing.JLabel lblMotivo = new javax.swing.JLabel();
        lblMotivo.setFont(new java.awt.Font("SansSerif", 1, 12));
        lblMotivo.setForeground(new java.awt.Color(198, 40, 40));
        lblMotivo.setAlignmentX(0.0f);
        pnlCentral.add(lblMotivo);
        labelsAptidao.put("motivo", lblMotivo);

        pnlCentral.add(javax.swing.Box.createVerticalGlue());
        
        javax.swing.JScrollPane scrollPane = new javax.swing.JScrollPane(pnlCentral);
        scrollPane.setBackground(new java.awt.Color(245, 246, 250));
        scrollPane.setBorder(null);
        painel.add(scrollPane, java.awt.BorderLayout.CENTER);

        return painel;
    }

  
    private void mostrarMinhaAptidao() {
        try {
            Doador doadorAtual = doadorController.buscarMeuPerfil();
            if (doadorAtual == null) {
                return;
            }

            br.vianna.hemominas.service.AptidaoService aptidaoService = 
                new br.vianna.hemominas.service.AptidaoService();
            
            boolean elegivel = aptidaoService.isElegivel(doadorAtual);
            java.time.LocalDate proximaData = aptidaoService.getProximaDataElegivel(doadorAtual);
            int diasFaltando = aptidaoService.getDiasFaltando(doadorAtual);
            int doacoesAno = aptidaoService.getDoacoesAnoAtual(doadorAtual.getId());
            int intervalo = aptidaoService.getIntervaloMinimo(doadorAtual);
            int limite = aptidaoService.getLimiteAnual(doadorAtual);
            String motivo = aptidaoService.getMotivoDaRestricao(doadorAtual);

            if (elegivel) {
                labelsAptidao.get("status").setText("Voce esta elegivel para agendar uma doacao");
                labelsAptidao.get("status").setForeground(new java.awt.Color(76, 175, 80));
            } else {
                labelsAptidao.get("status").setText("✗ Você não está elegível no momento");
                labelsAptidao.get("status").setForeground(new java.awt.Color(198, 40, 40));
            }

            if (proximaData != null) {
                labelsAptidao.get("proximaData").setText("Próxima data disponível: " + proximaData.format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")));
            }

            if (diasFaltando > 0) {
                labelsAptidao.get("diasFaltando").setText("Dias faltando: " + diasFaltando + " dias");
            } else {
                labelsAptidao.get("diasFaltando").setText("Você já pode agendar!");
            }

            labelsAptidao.get("doacoesAno").setText("Doações este ano: " + doacoesAno + " de " + limite);
            labelsAptidao.get("intervalo").setText("Intervalo mínimo entre doações: " + intervalo + " dias");
            labelsAptidao.get("limite").setText("Limite anual de doações: " + limite);

            if (motivo != null && !motivo.isEmpty()) {
                labelsAptidao.get("motivo").setText("Motivo: " + motivo);
            } else {
                labelsAptidao.get("motivo").setText("");
            }

            cardPanel.revalidate();
            cardPanel.repaint();
            cardLayout.show(cardPanel, "APTIDAO");
        } catch (Exception ex) {
        }
    }


    private void atualizarResumoAptidaoAgendamento() {
        new Thread(() -> {
            try {
                Doador doadorAtual = doadorController.buscarMeuPerfil();
                if (doadorAtual == null) {
                    return;
                }

                br.vianna.hemominas.service.AptidaoService aptidaoService = 
                    new br.vianna.hemominas.service.AptidaoService();
                
                boolean elegivel = aptidaoService.isElegivel(doadorAtual);
                java.time.LocalDate proximaData = aptidaoService.getProximaDataElegivel(doadorAtual);
                int diasFaltando = aptidaoService.getDiasFaltando(doadorAtual);
                int doacoesAno = aptidaoService.getDoacoesAnoAtual(doadorAtual.getId());
                int limite = aptidaoService.getLimiteAnual(doadorAtual);

                javax.swing.SwingUtilities.invokeLater(() -> {
                    synchronized(labelsAptidaoResumo) {

                        if (!labelsAptidaoResumo.containsKey("status") || 
                            !labelsAptidaoResumo.containsKey("detalhes") || 
                            !labelsAptidaoResumo.containsKey("doacoes")) {
                            return;
                        }

                        try {
                            javax.swing.JLabel lblStatus = labelsAptidaoResumo.get("status");
                            if (lblStatus != null) {
                                if (elegivel) {
                                    lblStatus.setText("Voce esta elegivel para agendar uma doacao agora!");
                                    lblStatus.setForeground(new java.awt.Color(76, 175, 80));
                                } else {
                                    lblStatus.setText("✗ Você não está elegível para agendar no momento");
                                    lblStatus.setForeground(new java.awt.Color(198, 40, 40));
                                }
                            }

                            String detalhes = "Próxima data: ";
                            if (proximaData != null) {
                                detalhes += proximaData.format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                                if (diasFaltando > 0) {
                                    detalhes += " (" + diasFaltando + " dias)";
                                }
                            }
                            javax.swing.JLabel lblDetalhes = labelsAptidaoResumo.get("detalhes");
                            if (lblDetalhes != null) {
                                lblDetalhes.setText(detalhes);
                            }

                            javax.swing.JLabel lblDoacoes = labelsAptidaoResumo.get("doacoes");
                            if (lblDoacoes != null) {
                                lblDoacoes.setText("Doações este ano: " + doacoesAno + " de " + limite);
                            }
                            
                            java.awt.Component parent = lblStatus != null ? lblStatus.getParent() : null;
                            if (parent != null) {
                                java.awt.Component grandParent = parent.getParent();
                                if (grandParent instanceof javax.swing.JComponent) {
                                    javax.swing.JComponent comp = (javax.swing.JComponent) grandParent;
                                    comp.revalidate();
                                    comp.repaint();
                                }
                            }
                        } catch (NullPointerException npe) {
                        }
                    }
                });
                
            } catch (Exception ex) {
            }
        }).start();
    }

    /**
     * @param args 
     */
    public static void main(String args[]) {

        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(MenuDoadorView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MenuDoadorView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MenuDoadorView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MenuDoadorView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
      
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new MenuDoadorView().setVisible(true);
            }
        });
    }

   
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenu jMenuConquistas;
    private javax.swing.JMenu jMenuDoações;
    private javax.swing.JMenu jMenuPerfil;
    private javax.swing.JMenu jMenuSair;
    private javax.swing.JMenuItem jMenuItemBuscaAgendamento;
    private javax.swing.JMenuItem jMenuItemHistoricoDoacao;
    private javax.swing.JMenuItem jMenuItemMeusAgendamentos;
    private javax.swing.JMenuItem jMenuItemMeuPerfil;
    private javax.swing.JMenuItem jMenuItemMinhasConquistas;
    private javax.swing.JMenuItem jMenuItemLogout;
    private javax.swing.JSeparator jSeparator1;
   
}
