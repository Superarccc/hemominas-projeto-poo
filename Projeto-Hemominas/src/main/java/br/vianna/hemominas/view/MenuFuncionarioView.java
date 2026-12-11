package br.vianna.hemominas.view;

import br.vianna.hemominas.controller.DoadorController;
import br.vianna.hemominas.controller.DoacaoController;
import br.vianna.hemominas.controller.FuncionarioController;
import br.vianna.hemominas.dto.ResultadoAutenticacao;
import br.vianna.hemominas.model.Doacao;
import br.vianna.hemominas.model.domain.FatorRh;
import br.vianna.hemominas.model.domain.SexoBiologico;
import br.vianna.hemominas.model.domain.TipoPerfil;
import br.vianna.hemominas.model.domain.TipoSanguineo;
import br.vianna.hemominas.model.user.Doador;
import br.vianna.hemominas.service.SessionContext;
import br.vianna.hemominas.service.AptidaoService;

import java.awt.CardLayout;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;


public class MenuFuncionarioView extends javax.swing.JFrame {

    private CardLayout cardLayout;
    private javax.swing.JPanel cardPanel;
    private DoadorController doadorController;
    private FuncionarioController funcionarioController;
    private DoacaoController doacaoController;

    public MenuFuncionarioView() {
        try {
            if (SessionContext.getInstance().getTipoPerfil() != TipoPerfil.FUNCIONARIO) {
                throw new RuntimeException("Acesso restrito a funcionários.");
            }

            this.doadorController = new DoadorController();
            this.funcionarioController = new FuncionarioController();
            this.doacaoController = new DoacaoController();

            initComponents();
            configurarAparencia();
        } catch (Exception ex) {
            System.err.println("ERRO ao criar MenuFuncionarioView: " + ex.getMessage());
            ex.printStackTrace();
            throw new RuntimeException("Erro ao abrir menu do funcionário: " + ex.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jMenuBar1 = new javax.swing.JMenuBar();
        jMenuCadastro = new javax.swing.JMenu();
        jMenuItemCadastroFuncionario = new javax.swing.JMenuItem();
        jMenuItemConsultarDoador = new javax.swing.JMenuItem();
        jMenuItemCadastroDoador = new javax.swing.JMenuItem();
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
        setSize(1000, 700);
        setLocationRelativeTo(null);

        jMenuCadastro.setText("Cadastro");
        jMenuCadastro.setFont(new java.awt.Font("SansSerif", 0, 11));

        jMenuItemCadastroFuncionario.setText("Cadastrar Funcionário");
        jMenuItemCadastroFuncionario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cardLayout.show(cardPanel, "CADASTRO_FUNCIONARIO");
            }
        });
        jMenuCadastro.add(jMenuItemCadastroFuncionario);

        jMenuItemCadastroDoador.setText("Cadastrar Doador");
        jMenuItemCadastroDoador.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cardLayout.show(cardPanel, "CADASTRO_DOADOR");
            }
        });
        jMenuCadastro.add(jMenuItemCadastroDoador);

        jMenuItemConsultarDoador.setText("Consultar Doador");
        jMenuItemConsultarDoador.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mostrarListarDoadores();
                cardLayout.show(cardPanel, "CONSULTA_DOADOR");
            }
        });
        jMenuCadastro.add(jMenuItemConsultarDoador);
        jMenuBar1.add(jMenuCadastro);

        jMenuDoações.setText("Doações");
        jMenuDoações.setFont(new java.awt.Font("SansSerif", 0, 11));

        jMenuItemAgendamento.setText("Agendamento");
        jMenuItemAgendamento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cardLayout.show(cardPanel, "AGENDAMENTO");
            }
        });
        jMenuDoações.add(jMenuItemAgendamento);

        jMenuItemTriagem.setText("Triagem e Avaliação");
        jMenuItemTriagem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cardLayout.show(cardPanel, "TRIAGEM");
            }
        });
        jMenuDoações.add(jMenuItemTriagem);

        jMenuItemRegistroDoacao.setText("Registro de Doação");
        jMenuItemRegistroDoacao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cardLayout.show(cardPanel, "REGISTRO_DOACAO");
            }
        });
        jMenuDoações.add(jMenuItemRegistroDoacao);

        jMenuItemHistoricoDoacao.setText("Histórico de Doações");
        jMenuItemHistoricoDoacao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cardLayout.show(cardPanel, "HISTORICO_DOACAO");
            }
        });
        jMenuDoações.add(jMenuItemHistoricoDoacao);

        jMenuDoações.add(jSeparator2);

        jMenuItemBuscaAtiva.setText("Busca Ativa de Doadores");
        jMenuItemBuscaAtiva.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cardLayout.show(cardPanel, "BUSCA_ATIVA");
            }
        });
        jMenuDoações.add(jMenuItemBuscaAtiva);
        jMenuBar1.add(jMenuDoações);

        jMenuRelatorio.setText("Relatório");
        jMenuRelatorio.setFont(new java.awt.Font("SansSerif", 0, 11));

        jMenuItemRelatorios.setText("Visualizar Relatórios");
        jMenuItemRelatorios.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cardLayout.show(cardPanel, "RELATORIOS");
            }
        });
        jMenuRelatorio.add(jMenuItemRelatorios);
        jMenuBar1.add(jMenuRelatorio);

        jMenuSair.setText("Sair");
        jMenuSair.setFont(new java.awt.Font("SansSerif", 0, 11));

        jMenuItemLogout.setText("Logout");
        jMenuItemLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SessionContext.getInstance().limpar();
                dispose();
                LoginView.main(null);
            }
        });
        jMenuSair.add(jMenuItemLogout);
        jMenuBar1.add(jMenuSair);

        setJMenuBar(jMenuBar1);

        cardLayout = new CardLayout();
        cardPanel = new javax.swing.JPanel(cardLayout);
        cardPanel.setBackground(new java.awt.Color(245, 246, 250));

        cardPanel.add(criarPainelInicial(), "INICIAL");
        cardPanel.add(criarPainelCadastroFuncionario(), "CADASTRO_FUNCIONARIO");
        cardPanel.add(criarPainelCadastroDoador(), "CADASTRO_DOADOR");
        cardPanel.add(criarPainelConsultarDoador(), "CONSULTA_DOADOR");
        cardPanel.add(criarPainelAgendamento(), "AGENDAMENTO");
        cardPanel.add(criarPainelTriagem(), "TRIAGEM");
        cardPanel.add(criarPainelRegistroDoacao(), "REGISTRO_DOACAO");
        cardPanel.add(criarPainelHistoricoDoacao(), "HISTORICO_DOACAO");
        cardPanel.add(criarPainelBuscaAtiva(), "BUSCA_ATIVA");
        cardPanel.add(criarPainelRelatorios(), "RELATORIOS");

        add(cardPanel);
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

    private javax.swing.JPanel criarPainelCadastroFuncionario() {
        javax.swing.JPanel painel = new javax.swing.JPanel(new java.awt.GridBagLayout());
        painel.setBackground(new java.awt.Color(245, 246, 250));

        javax.swing.JLabel lblTitulo = new javax.swing.JLabel("Cadastro de Funcionário");
        lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 18));
        lblTitulo.setForeground(new java.awt.Color(198, 40, 40));

        java.awt.GridBagConstraints gbc = new java.awt.GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new java.awt.Insets(10, 10, 20, 10);
        gbc.anchor = java.awt.GridBagConstraints.WEST;
        painel.add(lblTitulo, gbc);

        gbc.gridwidth = 1;
        gbc.fill = java.awt.GridBagConstraints.HORIZONTAL;

        javax.swing.JLabel lbNome = new javax.swing.JLabel("Nome:");
        lbNome.setFont(new java.awt.Font("SansSerif", 1, 12));
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.insets = new java.awt.Insets(5, 10, 5, 5);
        painel.add(lbNome, gbc);

        javax.swing.JTextField tfNome = new javax.swing.JTextField(30);
        gbc.gridx = 1;
        painel.add(tfNome, gbc);

        javax.swing.JLabel lbCpf = new javax.swing.JLabel("CPF:");
        lbCpf.setFont(new java.awt.Font("SansSerif", 1, 12));
        gbc.gridx = 0;
        gbc.gridy = 2;
        painel.add(lbCpf, gbc);

        javax.swing.JTextField tfCpf = new javax.swing.JTextField(30);
        gbc.gridx = 1;
        painel.add(tfCpf, gbc);

        javax.swing.JLabel lbTelefone = new javax.swing.JLabel("Telefone:");
        lbTelefone.setFont(new java.awt.Font("SansSerif", 1, 12));
        gbc.gridx = 0;
        gbc.gridy = 3;
        painel.add(lbTelefone, gbc);

        javax.swing.JTextField tfTelefone = new javax.swing.JTextField(30);
        gbc.gridx = 1;
        painel.add(tfTelefone, gbc);

        javax.swing.JLabel lbEmail = new javax.swing.JLabel("Email:");
        lbEmail.setFont(new java.awt.Font("SansSerif", 1, 12));
        gbc.gridx = 0;
        gbc.gridy = 4;
        painel.add(lbEmail, gbc);

        javax.swing.JTextField tfEmail = new javax.swing.JTextField(30);
        gbc.gridx = 1;
        painel.add(tfEmail, gbc);

        javax.swing.JLabel lbLogin = new javax.swing.JLabel("Login:");
        lbLogin.setFont(new java.awt.Font("SansSerif", 1, 12));
        gbc.gridx = 0;
        gbc.gridy = 5;
        painel.add(lbLogin, gbc);

        javax.swing.JTextField tfLogin = new javax.swing.JTextField(30);
        gbc.gridx = 1;
        painel.add(tfLogin, gbc);

        javax.swing.JLabel lbSenha = new javax.swing.JLabel("Senha:");
        lbSenha.setFont(new java.awt.Font("SansSerif", 1, 12));
        gbc.gridx = 0;
        gbc.gridy = 6;
        painel.add(lbSenha, gbc);

        javax.swing.JPasswordField pfSenha = new javax.swing.JPasswordField(30);
        gbc.gridx = 1;
        painel.add(pfSenha, gbc);

        javax.swing.JLabel lbConfirmarSenha = new javax.swing.JLabel("Confirmar Senha:");
        lbConfirmarSenha.setFont(new java.awt.Font("SansSerif", 1, 12));
        gbc.gridx = 0;
        gbc.gridy = 7;
        painel.add(lbConfirmarSenha, gbc);

        javax.swing.JPasswordField pfConfirmarSenha = new javax.swing.JPasswordField(30);
        gbc.gridx = 1;
        painel.add(pfConfirmarSenha, gbc);

        javax.swing.JButton btnSalvar = new javax.swing.JButton("Salvar");
        javax.swing.JButton btnLimpar = new javax.swing.JButton("Limpar");

        btnSalvar.addActionListener(e -> salvarNovoFuncionario(tfNome, tfCpf, tfTelefone, tfEmail, tfLogin, pfSenha, pfConfirmarSenha));
        btnLimpar.addActionListener(e -> {
            tfNome.setText("");
            tfCpf.setText("");
            tfTelefone.setText("");
            tfEmail.setText("");
            tfLogin.setText("");
            pfSenha.setText("");
            pfConfirmarSenha.setText("");
        });

        gbc.gridx = 0;
        gbc.gridy = 8;
        gbc.insets = new java.awt.Insets(20, 10, 10, 5);
        gbc.fill = java.awt.GridBagConstraints.NONE;
        painel.add(btnSalvar, gbc);

        gbc.gridx = 1;
        gbc.insets = new java.awt.Insets(20, 5, 10, 10);
        painel.add(btnLimpar, gbc);

        return painel;
    }

    private void salvarNovoFuncionario(javax.swing.JTextField tfNome, javax.swing.JTextField tfCpf,
                                       javax.swing.JTextField tfTelefone, javax.swing.JTextField tfEmail,
                                       javax.swing.JTextField tfLogin, javax.swing.JPasswordField pfSenha,
                                       javax.swing.JPasswordField pfConfirmarSenha) {

        String nome = tfNome.getText().trim();
        String cpf = tfCpf.getText().trim();
        String telefone = tfTelefone.getText().trim();
        String email = tfEmail.getText().trim();
        String login = tfLogin.getText().trim();
        String senha = new String(pfSenha.getPassword()).trim();
        String confirmarSenha = new String(pfConfirmarSenha.getPassword()).trim();

        if (nome.isEmpty() || cpf.isEmpty() || login.isEmpty() || senha.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos obrigatórios!",
                    "Validação", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!senha.equals(confirmarSenha)) {
            JOptionPane.showMessageDialog(this, "As senhas não conferem!",
                    "Validação", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (senha.length() < 6) {
            JOptionPane.showMessageDialog(this, "A senha deve ter no mínimo 6 caracteres!",
                    "Validação", JOptionPane.WARNING_MESSAGE);
            return;
        }

        ResultadoAutenticacao resultado = funcionarioController.registrarFuncionario(
                nome, cpf, telefone, email, login, senha);

        if (resultado.isSucesso()) {
            JOptionPane.showMessageDialog(this, "Funcionário cadastrado com sucesso!",
                    "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            tfNome.setText("");
            tfCpf.setText("");
            tfTelefone.setText("");
            tfEmail.setText("");
            tfLogin.setText("");
            pfSenha.setText("");
            pfConfirmarSenha.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "Erro: " + resultado.getMensagem(),
                    "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private javax.swing.JPanel criarPainelCadastroDoador() {
        javax.swing.JPanel painel = new javax.swing.JPanel(new java.awt.GridBagLayout());
        painel.setBackground(new java.awt.Color(245, 246, 250));

        javax.swing.JLabel lblTitulo = new javax.swing.JLabel("Cadastro de Doador");
        lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 18));
        lblTitulo.setForeground(new java.awt.Color(198, 40, 40));

        java.awt.GridBagConstraints gbc = new java.awt.GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new java.awt.Insets(10, 10, 20, 10);
        gbc.anchor = java.awt.GridBagConstraints.WEST;
        painel.add(lblTitulo, gbc);

        gbc.gridwidth = 1;
        gbc.fill = java.awt.GridBagConstraints.HORIZONTAL;

        int linha = 1;

        javax.swing.JLabel lbNome = new javax.swing.JLabel("Nome:");
        lbNome.setFont(new java.awt.Font("SansSerif", 1, 12));
        gbc.gridx = 0;
        gbc.gridy = linha;
        gbc.insets = new java.awt.Insets(5, 10, 5, 5);
        painel.add(lbNome, gbc);

        javax.swing.JTextField tfNome = new javax.swing.JTextField(30);
        gbc.gridx = 1;
        painel.add(tfNome, gbc);
        linha++;

        javax.swing.JLabel lbCpf = new javax.swing.JLabel("CPF:");
        lbCpf.setFont(new java.awt.Font("SansSerif", 1, 12));
        gbc.gridx = 0;
        gbc.gridy = linha;
        painel.add(lbCpf, gbc);

        javax.swing.JTextField tfCpf = new javax.swing.JTextField(30);
        gbc.gridx = 1;
        painel.add(tfCpf, gbc);
        linha++;

        javax.swing.JLabel lbTelefone = new javax.swing.JLabel("Telefone:");
        lbTelefone.setFont(new java.awt.Font("SansSerif", 1, 12));
        gbc.gridx = 0;
        gbc.gridy = linha;
        painel.add(lbTelefone, gbc);

        javax.swing.JTextField tfTelefone = new javax.swing.JTextField(30);
        gbc.gridx = 1;
        painel.add(tfTelefone, gbc);
        linha++;

        javax.swing.JLabel lbEmail = new javax.swing.JLabel("Email:");
        lbEmail.setFont(new java.awt.Font("SansSerif", 1, 12));
        gbc.gridx = 0;
        gbc.gridy = linha;
        painel.add(lbEmail, gbc);

        javax.swing.JTextField tfEmail = new javax.swing.JTextField(30);
        gbc.gridx = 1;
        painel.add(tfEmail, gbc);
        linha++;

        javax.swing.JLabel lbDataNascimento = new javax.swing.JLabel("Data Nascimento (DD/MM/YYYY):");
        lbDataNascimento.setFont(new java.awt.Font("SansSerif", 1, 12));
        gbc.gridx = 0;
        gbc.gridy = linha;
        painel.add(lbDataNascimento, gbc);

        javax.swing.JTextField tfDataNascimento = new javax.swing.JTextField(30);
        gbc.gridx = 1;
        painel.add(tfDataNascimento, gbc);
        linha++;

        javax.swing.JLabel lbPeso = new javax.swing.JLabel("Peso (kg):");
        lbPeso.setFont(new java.awt.Font("SansSerif", 1, 12));
        gbc.gridx = 0;
        gbc.gridy = linha;
        painel.add(lbPeso, gbc);

        javax.swing.JTextField tfPeso = new javax.swing.JTextField(30);
        gbc.gridx = 1;
        painel.add(tfPeso, gbc);
        linha++;

        javax.swing.JLabel lbSexo = new javax.swing.JLabel("Sexo Biológico:");
        lbSexo.setFont(new java.awt.Font("SansSerif", 1, 12));
        gbc.gridx = 0;
        gbc.gridy = linha;
        painel.add(lbSexo, gbc);

        javax.swing.JComboBox<SexoBiologico> cmbSexo = new javax.swing.JComboBox<>(SexoBiologico.values());
        gbc.gridx = 1;
        painel.add(cmbSexo, gbc);
        linha++;

        javax.swing.JLabel lbTipo = new javax.swing.JLabel("Tipo Sanguíneo:");
        lbTipo.setFont(new java.awt.Font("SansSerif", 1, 12));
        gbc.gridx = 0;
        gbc.gridy = linha;
        painel.add(lbTipo, gbc);

        javax.swing.JComboBox<TipoSanguineo> cmbTipo = new javax.swing.JComboBox<>(TipoSanguineo.values());
        gbc.gridx = 1;
        painel.add(cmbTipo, gbc);
        linha++;

        javax.swing.JLabel lbFator = new javax.swing.JLabel("Fator RH:");
        lbFator.setFont(new java.awt.Font("SansSerif", 1, 12));
        gbc.gridx = 0;
        gbc.gridy = linha;
        painel.add(lbFator, gbc);

        javax.swing.JComboBox<FatorRh> cmbFator = new javax.swing.JComboBox<>(FatorRh.values());
        gbc.gridx = 1;
        painel.add(cmbFator, gbc);
        linha++;

        javax.swing.JButton btnSalvar = new javax.swing.JButton("Salvar");
        javax.swing.JButton btnLimpar = new javax.swing.JButton("Limpar");

        btnSalvar.addActionListener(e -> salvarNovoDoador(tfNome, tfCpf, tfTelefone, tfEmail, tfDataNascimento,
                tfPeso, cmbSexo, cmbTipo, cmbFator));
        btnLimpar.addActionListener(e -> {
            tfNome.setText("");
            tfCpf.setText("");
            tfTelefone.setText("");
            tfEmail.setText("");
            tfDataNascimento.setText("");
            tfPeso.setText("");
            cmbSexo.setSelectedIndex(0);
            cmbTipo.setSelectedIndex(0);
            cmbFator.setSelectedIndex(0);
        });

        gbc.gridx = 0;
        gbc.gridy = linha;
        gbc.insets = new java.awt.Insets(20, 10, 10, 5);
        gbc.fill = java.awt.GridBagConstraints.NONE;
        painel.add(btnSalvar, gbc);

        gbc.gridx = 1;
        gbc.insets = new java.awt.Insets(20, 5, 10, 10);
        painel.add(btnLimpar, gbc);

        return painel;
    }

    private void salvarNovoDoador(javax.swing.JTextField tfNome, javax.swing.JTextField tfCpf,
                                  javax.swing.JTextField tfTelefone, javax.swing.JTextField tfEmail,
                                  javax.swing.JTextField tfDataNascimento, javax.swing.JTextField tfPeso,
                                  javax.swing.JComboBox<SexoBiologico> cmbSexo,
                                  javax.swing.JComboBox<TipoSanguineo> cmbTipo,
                                  javax.swing.JComboBox<FatorRh> cmbFator) {

        String nome = tfNome.getText().trim();
        String cpf = tfCpf.getText().trim();
        String telefone = tfTelefone.getText().trim();
        String email = tfEmail.getText().trim();
        String dataNascStr = tfDataNascimento.getText().trim();
        String pesoStr = tfPeso.getText().trim();

        if (nome.isEmpty() || cpf.isEmpty() || dataNascStr.isEmpty() || pesoStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos obrigatórios!",
                    "Validação", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            LocalDate dataNascimento = LocalDate.parse(dataNascStr, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            double peso = Double.parseDouble(pesoStr);

            if (peso <= 0 || peso > 300) {
                JOptionPane.showMessageDialog(this, "Peso inválido! Use valores entre 1 e 300 kg",
                        "Validação", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Doador novoDoador = new Doador(0, nome, cpf, telefone, email, dataNascimento,
                    (SexoBiologico) cmbSexo.getSelectedItem(), peso,
                    (TipoSanguineo) cmbTipo.getSelectedItem(), (FatorRh) cmbFator.getSelectedItem());

            if (doadorController.criarDoador(novoDoador)) {
                JOptionPane.showMessageDialog(this, "Doador cadastrado com sucesso!",
                        "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                tfNome.setText("");
                tfCpf.setText("");
                tfTelefone.setText("");
                tfEmail.setText("");
                tfDataNascimento.setText("");
                tfPeso.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao cadastrar doador!",
                        "Erro", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage(),
                    "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private javax.swing.JPanel criarPainelConsultarDoador() {
        javax.swing.JPanel painel = new javax.swing.JPanel(new java.awt.BorderLayout());
        painel.setBackground(new java.awt.Color(245, 246, 250));

        javax.swing.JLabel lblTitulo = new javax.swing.JLabel("Consultar Doadores");
        lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 18));
        lblTitulo.setForeground(new java.awt.Color(198, 40, 40));
        lblTitulo.setBorder(new javax.swing.border.EmptyBorder(10, 10, 10, 10));
        painel.add(lblTitulo, java.awt.BorderLayout.NORTH);

        String[] colunas = {"ID", "Nome", "CPF", "Tipo Sanguíneo", "Fator RH", "Telefone"};
        DefaultTableModel modelo = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable tabela = new JTable(modelo);
        tabela.setDefaultEditor(Object.class, null);
        tabela.setName("tabelaDoadores");
        tabela.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    int row = tabela.getSelectedRow();
                    if (row != -1) {
                        int doadorId = (int) modelo.getValueAt(row, 0);
                        editarDoador(doadorId);
                    }
                }
            }
        });

        javax.swing.JScrollPane scrollPane = new javax.swing.JScrollPane(tabela);
        painel.add(scrollPane, java.awt.BorderLayout.CENTER);

        return painel;
    }

    private void mostrarListarDoadores() {
        java.awt.Component[] componentes = cardPanel.getComponents();
        for (java.awt.Component comp : componentes) {
            if (comp instanceof javax.swing.JPanel) {
                javax.swing.JPanel painelCons = (javax.swing.JPanel) comp;
                for (java.awt.Component subcomp : painelCons.getComponents()) {
                    if (subcomp instanceof javax.swing.JScrollPane) {
                        javax.swing.JScrollPane scrollPane = (javax.swing.JScrollPane) subcomp;
                        if (scrollPane.getViewport().getView() instanceof JTable) {
                            JTable tabela = (JTable) scrollPane.getViewport().getView();
                            if ("tabelaDoadores".equals(tabela.getName())) {
                                DefaultTableModel modelo = (DefaultTableModel) tabela.getModel();
                                modelo.setRowCount(0);

                                List<Doador> doadores = doadorController.listarTodos();
                                for (Doador d : doadores) {
                                    modelo.addRow(new Object[]{
                                        d.getId(),
                                        d.getNome(),
                                        d.getCpf(),
                                        d.getTipoSanguineo() != null ? d.getTipoSanguineo() : "N/A",
                                        d.getFatorRh() != null ? d.getFatorRh() : "N/A",
                                        d.getTelefone() != null ? d.getTelefone() : "N/A"
                                    });
                                }
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    private void editarDoador(int doadorId) {
        Doador doador = doadorController.buscarPorId(doadorId);
        if (doador == null) {
            JOptionPane.showMessageDialog(this, "Doador não encontrado!");
            return;
        }

        javax.swing.JDialog dlg = new javax.swing.JDialog(this, "Editar Doador", true);
        dlg.setSize(500, 400);
        dlg.setLocationRelativeTo(this);

        javax.swing.JPanel painelEdicao = new javax.swing.JPanel(new java.awt.GridBagLayout());
        painelEdicao.setBackground(new java.awt.Color(245, 246, 250));
        painelEdicao.setBorder(new javax.swing.border.EmptyBorder(15, 15, 15, 15));

        java.awt.GridBagConstraints gbc = new java.awt.GridBagConstraints();
        gbc.insets = new java.awt.Insets(5, 5, 5, 5);
        gbc.anchor = java.awt.GridBagConstraints.WEST;
        gbc.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        int linha = 0;

        javax.swing.JLabel lbNome = new javax.swing.JLabel("Nome:");
        lbNome.setFont(new java.awt.Font("SansSerif", 1, 12));
        gbc.gridx = 0;
        gbc.gridy = linha;
        painelEdicao.add(lbNome, gbc);

        javax.swing.JTextField tfNome = new javax.swing.JTextField(doador.getNome(), 30);
        gbc.gridx = 1;
        painelEdicao.add(tfNome, gbc);
        linha++;

        javax.swing.JLabel lbCpf = new javax.swing.JLabel("CPF:");
        lbCpf.setFont(new java.awt.Font("SansSerif", 1, 12));
        gbc.gridx = 0;
        gbc.gridy = linha;
        painelEdicao.add(lbCpf, gbc);

        javax.swing.JTextField tfCpf = new javax.swing.JTextField(doador.getCpf(), 30);
        tfCpf.setEditable(false);
        gbc.gridx = 1;
        painelEdicao.add(tfCpf, gbc);
        linha++;

        javax.swing.JLabel lbTelefone = new javax.swing.JLabel("Telefone:");
        lbTelefone.setFont(new java.awt.Font("SansSerif", 1, 12));
        gbc.gridx = 0;
        gbc.gridy = linha;
        painelEdicao.add(lbTelefone, gbc);

        javax.swing.JTextField tfTelefone = new javax.swing.JTextField(doador.getTelefone() != null ? doador.getTelefone() : "", 30);
        gbc.gridx = 1;
        painelEdicao.add(tfTelefone, gbc);
        linha++;

        javax.swing.JLabel lbEmail = new javax.swing.JLabel("Email:");
        lbEmail.setFont(new java.awt.Font("SansSerif", 1, 12));
        gbc.gridx = 0;
        gbc.gridy = linha;
        painelEdicao.add(lbEmail, gbc);

        javax.swing.JTextField tfEmail = new javax.swing.JTextField(doador.getEmail() != null ? doador.getEmail() : "", 30);
        gbc.gridx = 1;
        painelEdicao.add(tfEmail, gbc);
        linha++;

        javax.swing.JLabel lbPeso = new javax.swing.JLabel("Peso (kg):");
        lbPeso.setFont(new java.awt.Font("SansSerif", 1, 12));
        gbc.gridx = 0;
        gbc.gridy = linha;
        painelEdicao.add(lbPeso, gbc);

        javax.swing.JTextField tfPeso = new javax.swing.JTextField(String.valueOf(doador.getPeso()), 30);
        gbc.gridx = 1;
        painelEdicao.add(tfPeso, gbc);
        linha++;

        javax.swing.JButton btnSalvar = new javax.swing.JButton("Salvar");
        javax.swing.JButton btnCancelar = new javax.swing.JButton("Cancelar");

        btnSalvar.addActionListener(e -> {
            try {
                doador.setNome(tfNome.getText());
                doador.setTelefone(tfTelefone.getText());
                doador.setEmail(tfEmail.getText());
                doador.setPeso(Double.parseDouble(tfPeso.getText()));

                if (doadorController.atualizarDoador(doador)) {
                    JOptionPane.showMessageDialog(dlg, "Doador atualizado com sucesso!");
                    mostrarListarDoadores();
                    dlg.dispose();
                } else {
                    JOptionPane.showMessageDialog(dlg, "Erro ao atualizar!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dlg, "Erro: " + ex.getMessage());
            }
        });

        btnCancelar.addActionListener(e -> dlg.dispose());

        gbc.gridx = 0;
        gbc.gridy = linha;
        gbc.insets = new java.awt.Insets(20, 5, 5, 5);
        gbc.fill = java.awt.GridBagConstraints.NONE;
        painelEdicao.add(btnSalvar, gbc);

        gbc.gridx = 1;
        painelEdicao.add(btnCancelar, gbc);

        dlg.setContentPane(painelEdicao);
        dlg.setVisible(true);
    }

    private javax.swing.JPanel criarPainelAgendamento() {
        javax.swing.JPanel painel = new javax.swing.JPanel(new java.awt.BorderLayout());
        painel.setBackground(new java.awt.Color(245, 246, 250));

        javax.swing.JLabel lblTitulo = new javax.swing.JLabel("Agendamento de Doações");
        lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 18));
        lblTitulo.setForeground(new java.awt.Color(198, 40, 40));
        lblTitulo.setBorder(new javax.swing.border.EmptyBorder(10, 10, 10, 10));
        painel.add(lblTitulo, java.awt.BorderLayout.NORTH);

        String[] colunas = {"ID", "Doador", "Data Agendamento", "Status", "Unidade"};
        DefaultTableModel modelo = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable tabela = new JTable(modelo);
        tabela.setName("tabelaAgendamento");

        javax.swing.JScrollPane scrollPane = new javax.swing.JScrollPane(tabela);
        painel.add(scrollPane, java.awt.BorderLayout.CENTER);

        javax.swing.JPanel painelBotoes = new javax.swing.JPanel();
        javax.swing.JButton btnAtualizar = new javax.swing.JButton("Atualizar");
        btnAtualizar.addActionListener(e -> carregarAgendamentos(modelo));
        painelBotoes.add(btnAtualizar);

        javax.swing.JButton btnCancelar = new javax.swing.JButton("Cancelar selecionada");
        btnCancelar.addActionListener(e -> {
            int linha = tabela.getSelectedRow();

            if (linha == -1) {
                javax.swing.JOptionPane.showMessageDialog(
                    painel,
                    "Selecione uma doação para cancelar."
                );
                return;
            }

            int doacaoId = (int) modelo.getValueAt(linha, 0);

            int confirmacao = javax.swing.JOptionPane.showConfirmDialog(
                painel,
                "Tem certeza de que deseja cancelar esta doação?",
                "Confirmar cancelamento",
                javax.swing.JOptionPane.YES_NO_OPTION
            );

            if (confirmacao != javax.swing.JOptionPane.YES_OPTION) {
                return;
            }

            String resultado = doacaoController.cancelarDoacao(doacaoId);

            javax.swing.JOptionPane.showMessageDialog(painel, resultado);

            carregarAgendamentos(modelo);
        });
        painelBotoes.add(btnCancelar);
        painel.add(painelBotoes, java.awt.BorderLayout.SOUTH);

        carregarAgendamentos(modelo);
        return painel;
    }

    private void carregarAgendamentos(DefaultTableModel modelo) {
        modelo.setRowCount(0);
        List<Doacao> doacoes = doacaoController.listarHistorico();
        for (Doacao d : doacoes) {
            if (d.getStatus() == br.vianna.hemominas.model.domain.StatusDoacao.AGENDADA) {
                modelo.addRow(new Object[]{
                    d.getId(),
                    d.getDoador() != null ? d.getDoador().getNome() : "N/A",
                    d.getDataAgendamento(),
                    d.getStatus(),
                    d.getUnidade() != null ? d.getUnidade().getNome() : "N/A"
                });
            }
        }
    }

    private javax.swing.JPanel criarPainelTriagem() {
        javax.swing.JPanel painel = new javax.swing.JPanel(new java.awt.BorderLayout());
        painel.setBackground(new java.awt.Color(245, 246, 250));

        javax.swing.JLabel lblTitulo = new javax.swing.JLabel("Triagem e Avaliação");
        lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 18));
        lblTitulo.setForeground(new java.awt.Color(198, 40, 40));
        lblTitulo.setBorder(new javax.swing.border.EmptyBorder(10, 10, 10, 10));
        painel.add(lblTitulo, java.awt.BorderLayout.NORTH);

        String[] colunas = {"ID", "Doador", "Data Agendamento", "Status", "Ação"};
        DefaultTableModel modelo = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 4;
            }
        };
        JTable tabela = new JTable(modelo);
        tabela.setName("tabelaTriagem");

        javax.swing.JScrollPane scrollPane = new javax.swing.JScrollPane(tabela);
        painel.add(scrollPane, java.awt.BorderLayout.CENTER);

        javax.swing.JPanel painelBotoes = new javax.swing.JPanel();
        javax.swing.JButton btnAtualizar = new javax.swing.JButton("Atualizar");
        btnAtualizar.addActionListener(e -> carregarTriagem(modelo));
        painelBotoes.add(btnAtualizar);
        painel.add(painelBotoes, java.awt.BorderLayout.SOUTH);

        carregarTriagem(modelo);
        return painel;
    }

    private void carregarTriagem(DefaultTableModel modelo) {
        modelo.setRowCount(0);
        List<Doacao> doacoes = doacaoController.listarParaTriagem();
        for (Doacao d : doacoes) {
            modelo.addRow(new Object[]{
                d.getId(),
                d.getDoador() != null ? d.getDoador().getNome() : "N/A",
                d.getDataAgendamento(),
                d.getStatus(),
                "Aprovar / Rejeitar"
            });
        }
    }

    private javax.swing.JPanel criarPainelRegistroDoacao() {
        javax.swing.JPanel painel = new javax.swing.JPanel(new java.awt.BorderLayout());
        painel.setBackground(new java.awt.Color(245, 246, 250));

        javax.swing.JLabel lblTitulo = new javax.swing.JLabel("Registro de Doação");
        lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 18));
        lblTitulo.setForeground(new java.awt.Color(198, 40, 40));
        lblTitulo.setBorder(new javax.swing.border.EmptyBorder(10, 10, 10, 10));
        painel.add(lblTitulo, java.awt.BorderLayout.NORTH);

        String[] colunas = {"ID", "Doador", "Data Agendamento", "Status", "Bolsa", "Ação"};
        DefaultTableModel modelo = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 5;
            }
        };
        JTable tabela = new JTable(modelo);
        tabela.setName("tabelaRegistro");

        javax.swing.JScrollPane scrollPane = new javax.swing.JScrollPane(tabela);
        painel.add(scrollPane, java.awt.BorderLayout.CENTER);

        javax.swing.JPanel painelBotoes = new javax.swing.JPanel();
        javax.swing.JButton btnAtualizar = new javax.swing.JButton("Atualizar");
        btnAtualizar.addActionListener(e -> carregarRegistro(modelo));
        painelBotoes.add(btnAtualizar);

        javax.swing.JButton btnConcluir = new javax.swing.JButton("Concluir selecionada");
        btnConcluir.addActionListener(e -> {
            int linha = tabela.getSelectedRow();

            if (linha == -1) {
                javax.swing.JOptionPane.showMessageDialog(
                    painel,
                    "Selecione uma doação na tabela."
                );
                return;
            }

            int doacaoId = (int) modelo.getValueAt(linha, 0);

            String identificadorBolsa = javax.swing.JOptionPane.showInputDialog(
                painel,
                "Informe o identificador da bolsa:"
            );

            if (identificadorBolsa == null || identificadorBolsa.trim().isEmpty()) {
                return;
            }

            String resultado = doacaoController.concluirDoacao(
                doacaoId,
                identificadorBolsa
            );

            javax.swing.JOptionPane.showMessageDialog(painel, resultado);
            carregarRegistro(modelo);
        });
        painelBotoes.add(btnConcluir);
        painel.add(painelBotoes, java.awt.BorderLayout.SOUTH);

        carregarRegistro(modelo);
        return painel;
    }

    private void carregarRegistro(DefaultTableModel modelo) {
        modelo.setRowCount(0);
        List<Doacao> doacoes = doacaoController.listarHistorico();
        for (Doacao d : doacoes) {
            if (d.getStatus() == br.vianna.hemominas.model.domain.StatusDoacao.TRIADA_APTA) {
                modelo.addRow(new Object[]{
                    d.getId(),
                    d.getDoador() != null ? d.getDoador().getNome() : "N/A",
                    d.getDataAgendamento(),
                    d.getStatus(),
                    d.getIdentificadorBolsa() != null ? d.getIdentificadorBolsa() : "-",
                    "Concluir"
                });
            }
        }
    }

    private javax.swing.JPanel criarPainelHistoricoDoacao() {
        javax.swing.JPanel painel = new javax.swing.JPanel(new java.awt.BorderLayout());
        painel.setBackground(new java.awt.Color(245, 246, 250));

        javax.swing.JLabel lblTitulo = new javax.swing.JLabel("Histórico de Doações");
        lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 18));
        lblTitulo.setForeground(new java.awt.Color(198, 40, 40));
        lblTitulo.setBorder(new javax.swing.border.EmptyBorder(10, 10, 10, 10));
        painel.add(lblTitulo, java.awt.BorderLayout.NORTH);

        String[] colunas = {"ID", "Doador", "Data Agendamento", "Data Efetiva", "Status", "Unidade"};
        DefaultTableModel modelo = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable tabela = new JTable(modelo);
        tabela.setName("tabelaHistorico");

        javax.swing.JScrollPane scrollPane = new javax.swing.JScrollPane(tabela);
        painel.add(scrollPane, java.awt.BorderLayout.CENTER);

        javax.swing.JPanel painelBotoes = new javax.swing.JPanel();
        javax.swing.JButton btnAtualizar = new javax.swing.JButton("Atualizar");
        btnAtualizar.addActionListener(e -> carregarHistorico(modelo));
        painelBotoes.add(btnAtualizar);
        painel.add(painelBotoes, java.awt.BorderLayout.SOUTH);

        carregarHistorico(modelo);
        return painel;
    }

    private void carregarHistorico(DefaultTableModel modelo) {
        modelo.setRowCount(0);
        List<Doacao> doacoes = doacaoController.listarHistorico();
        for (Doacao d : doacoes) {
            String dataEfetiva;
            if (d.getDataEfetiva() != null) {

                dataEfetiva = d.getDataEfetiva().toLocalDate().toString();
            } else {

                dataEfetiva = d.getDataAgendamento().toString();
            }

            modelo.addRow(new Object[]{
                d.getId(),
                d.getDoador() != null ? d.getDoador().getNome() : "N/A",
                d.getDataAgendamento(),
                dataEfetiva,
                d.getStatus(),
                d.getUnidade() != null ? d.getUnidade().getNome() : "N/A"
            });
        }
    }

    private javax.swing.JPanel criarPainelBuscaAtiva() {
        javax.swing.JPanel painel = new javax.swing.JPanel();
        painel.setLayout(new java.awt.GridBagLayout());
        painel.setBackground(new java.awt.Color(245, 246, 250));

        java.awt.GridBagConstraints gbc = new java.awt.GridBagConstraints();


        javax.swing.JLabel lblTitulo = new javax.swing.JLabel("Busca Ativa de Doadores");
        lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 18));
        lblTitulo.setForeground(new java.awt.Color(198, 40, 40));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        gbc.insets = new java.awt.Insets(20, 20, 20, 20);
        gbc.anchor = java.awt.GridBagConstraints.WEST;
        gbc.weightx = 1.0;
        painel.add(lblTitulo, gbc);


        javax.swing.JPanel painelFiltros = new javax.swing.JPanel();
        painelFiltros.setLayout(new java.awt.GridBagLayout());
        painelFiltros.setBackground(new java.awt.Color(245, 246, 250));
        painelFiltros.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        java.awt.GridBagConstraints gbcFiltros = new java.awt.GridBagConstraints();


        javax.swing.JLabel lblTipo = new javax.swing.JLabel("Buscar por Tipo Sanguíneo:");
        lblTipo.setFont(new java.awt.Font("SansSerif", 0, 12));
        gbcFiltros.gridx = 0;
        gbcFiltros.gridy = 0;
        gbcFiltros.insets = new java.awt.Insets(10, 10, 10, 5);
        gbcFiltros.anchor = java.awt.GridBagConstraints.WEST;
        painelFiltros.add(lblTipo, gbcFiltros);


        javax.swing.JComboBox<String> cmbTipo = new javax.swing.JComboBox<>(
            new String[]{"Todos", "O", "A", "B", "AB"});
        cmbTipo.setBackground(java.awt.Color.WHITE);
        cmbTipo.setFont(new java.awt.Font("SansSerif", 0, 11));
        gbcFiltros.gridx = 1;
        gbcFiltros.gridy = 0;
        gbcFiltros.insets = new java.awt.Insets(10, 0, 10, 10);
        gbcFiltros.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gbcFiltros.weightx = 0.3;
        painelFiltros.add(cmbTipo, gbcFiltros);


        javax.swing.JButton btnBuscar = new javax.swing.JButton("Buscar");
        btnBuscar.setBackground(new java.awt.Color(198, 40, 40));
        btnBuscar.setForeground(java.awt.Color.WHITE);
        btnBuscar.setFont(new java.awt.Font("SansSerif", 1, 11));
        btnBuscar.setFocusPainted(false);
        gbcFiltros.gridx = 2;
        gbcFiltros.gridy = 0;
        gbcFiltros.insets = new java.awt.Insets(10, 10, 10, 10);
        gbcFiltros.fill = java.awt.GridBagConstraints.NONE;
        gbcFiltros.weightx = 0;
        painelFiltros.add(btnBuscar, gbcFiltros);


        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gbc.insets = new java.awt.Insets(10, 20, 10, 20);
        gbc.weightx = 1.0;
        painel.add(painelFiltros, gbc);


        String[] colunas = {"ID", "Nome", "CPF", "Tipo Sanguíneo", "Fator RH", "Telefone", "Aptidão"};
        DefaultTableModel modelo = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable tabela = new JTable(modelo);
        tabela.setRowHeight(25);
        tabela.setFont(new java.awt.Font("SansSerif", 0, 11));
        tabela.getTableHeader().setFont(new java.awt.Font("SansSerif", 1, 11));
        tabela.getTableHeader().setBackground(new java.awt.Color(198, 40, 40));
        tabela.getTableHeader().setForeground(java.awt.Color.WHITE);

        javax.swing.JScrollPane scrollPane = new javax.swing.JScrollPane(tabela);
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.fill = java.awt.GridBagConstraints.BOTH;
        gbc.weighty = 1.0;
        gbc.weightx = 1.0;
        gbc.insets = new java.awt.Insets(10, 20, 20, 20);
        painel.add(scrollPane, gbc);
        AptidaoService aptidaoService = new AptidaoService();
        btnBuscar.addActionListener(e -> {
            modelo.setRowCount(0);
            String tipoSelecionado = (String) cmbTipo.getSelectedItem();
            List<Doador> doadores = doadorController.listarTodos();
            for (Doador d : doadores) {
                if ("Todos".equals(tipoSelecionado) ||
                    (d.getTipoSanguineo() != null && d.getTipoSanguineo().toString().equals(tipoSelecionado))) {
                    modelo.addRow(new Object[]{
                        d.getId(),
                        d.getNome(),
                        d.getCpf(),
                        d.getTipoSanguineo(),
                        d.getFatorRh(),
                        d.getTelefone(),
                        aptidaoService.isElegivel(d) ? "Apto" : "Inapto"
                    });
                }
            }
        });

        return painel;
    }

    private javax.swing.JPanel criarPainelRelatorios() {
        javax.swing.JPanel painel = new javax.swing.JPanel();
        painel.setLayout(new java.awt.GridBagLayout());
        painel.setBackground(new java.awt.Color(245, 246, 250));

        java.awt.GridBagConstraints gbc = new java.awt.GridBagConstraints();


        javax.swing.JLabel lblTitulo = new javax.swing.JLabel("Relatórios");
        lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 18));
        lblTitulo.setForeground(new java.awt.Color(198, 40, 40));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new java.awt.Insets(20, 20, 20, 20);
        painel.add(lblTitulo, gbc);


        javax.swing.JPanel painelFiltros = new javax.swing.JPanel();
        painelFiltros.setLayout(new java.awt.GridBagLayout());
        painelFiltros.setBackground(new java.awt.Color(245, 246, 250));
        painelFiltros.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        java.awt.GridBagConstraints gbcFiltros = new java.awt.GridBagConstraints();


        javax.swing.JLabel lblPeriodo = new javax.swing.JLabel("Período:");
        lblPeriodo.setFont(new java.awt.Font("SansSerif", 0, 12));
        gbcFiltros.gridx = 0;
        gbcFiltros.gridy = 0;
        gbcFiltros.insets = new java.awt.Insets(10, 10, 10, 5);
        gbcFiltros.anchor = java.awt.GridBagConstraints.WEST;
        painelFiltros.add(lblPeriodo, gbcFiltros);


        String[] periodos = {"Últimos 30 dias", "Últimos 90 dias", "Últimos 6 meses", "Este ano", "Personalizado"};
        javax.swing.JComboBox<String> cmbPeriodo = new javax.swing.JComboBox<>(periodos);
        cmbPeriodo.setBackground(java.awt.Color.WHITE);
        cmbPeriodo.setFont(new java.awt.Font("SansSerif", 0, 11));
        gbcFiltros.gridx = 1;
        gbcFiltros.gridy = 0;
        gbcFiltros.insets = new java.awt.Insets(10, 0, 10, 10);
        gbcFiltros.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gbcFiltros.weightx = 0.3;
        painelFiltros.add(cmbPeriodo, gbcFiltros);


        javax.swing.JLabel lblTipoRelatorio = new javax.swing.JLabel("Tipo de Relatório:");
        lblTipoRelatorio.setFont(new java.awt.Font("SansSerif", 0, 12));
        gbcFiltros.gridx = 2;
        gbcFiltros.gridy = 0;
        gbcFiltros.insets = new java.awt.Insets(10, 10, 10, 5);
        gbcFiltros.weightx = 0;
        gbcFiltros.fill = java.awt.GridBagConstraints.NONE;
        gbcFiltros.anchor = java.awt.GridBagConstraints.WEST;
        painelFiltros.add(lblTipoRelatorio, gbcFiltros);


        String[] tiposRelatorio = {"Doações Realizadas", "Doadores Cadastrados", "Triagens Realizadas"};
        javax.swing.JComboBox<String> cmbTipoRelatorio = new javax.swing.JComboBox<>(tiposRelatorio);
        cmbTipoRelatorio.setBackground(java.awt.Color.WHITE);
        cmbTipoRelatorio.setFont(new java.awt.Font("SansSerif", 0, 11));
        gbcFiltros.gridx = 3;
        gbcFiltros.gridy = 0;
        gbcFiltros.insets = new java.awt.Insets(10, 0, 10, 10);
        gbcFiltros.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gbcFiltros.weightx = 0.3;
        painelFiltros.add(cmbTipoRelatorio, gbcFiltros);


        javax.swing.JButton btnGerar = new javax.swing.JButton("Gerar");
        btnGerar.setBackground(new java.awt.Color(198, 40, 40));
        btnGerar.setForeground(java.awt.Color.WHITE);
        btnGerar.setFont(new java.awt.Font("SansSerif", 1, 11));
        btnGerar.setFocusPainted(false);
        gbcFiltros.gridx = 4;
        gbcFiltros.gridy = 0;
        gbcFiltros.insets = new java.awt.Insets(10, 10, 10, 10);
        gbcFiltros.fill = java.awt.GridBagConstraints.NONE;
        gbcFiltros.weightx = 0;
        painelFiltros.add(btnGerar, gbcFiltros);


        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gbc.insets = new java.awt.Insets(10, 20, 10, 20);
        painel.add(painelFiltros, gbc);


        String[] colunas = {"Data", "Tipo", "Quantidade", "Descrição"};
        DefaultTableModel modelo = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable tabela = new JTable(modelo);
        tabela.setRowHeight(25);
        tabela.setFont(new java.awt.Font("SansSerif", 0, 11));
        tabela.getTableHeader().setFont(new java.awt.Font("SansSerif", 1, 11));
        tabela.getTableHeader().setBackground(new java.awt.Color(198, 40, 40));
        tabela.getTableHeader().setForeground(java.awt.Color.WHITE);


        tabela.getColumnModel().getColumn(0).setPreferredWidth(80);
        tabela.getColumnModel().getColumn(1).setPreferredWidth(100);
        tabela.getColumnModel().getColumn(2).setPreferredWidth(100);
        tabela.getColumnModel().getColumn(3).setPreferredWidth(300);

        javax.swing.JScrollPane scrollPane = new javax.swing.JScrollPane(tabela);
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.fill = java.awt.GridBagConstraints.BOTH;
        gbc.weighty = 1.0;
        gbc.insets = new java.awt.Insets(10, 20, 20, 20);
        painel.add(scrollPane, gbc);


        javax.swing.JPanel painelAcoes = new javax.swing.JPanel();
        painelAcoes.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT));
        painelAcoes.setBackground(new java.awt.Color(245, 246, 250));

        javax.swing.JButton btnExportar = new javax.swing.JButton("Exportar");
        btnExportar.setBackground(new java.awt.Color(198, 40, 40));
        btnExportar.setForeground(java.awt.Color.WHITE);
        btnExportar.setFont(new java.awt.Font("SansSerif", 1, 11));
        btnExportar.setFocusPainted(false);
        painelAcoes.add(btnExportar);

        javax.swing.JButton btnImprimir = new javax.swing.JButton("Imprimir");
        btnImprimir.setBackground(new java.awt.Color(198, 40, 40));
        btnImprimir.setForeground(java.awt.Color.WHITE);
        btnImprimir.setFont(new java.awt.Font("SansSerif", 1, 11));
        btnImprimir.setFocusPainted(false);
        painelAcoes.add(btnImprimir);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gbc.weighty = 0;
        gbc.insets = new java.awt.Insets(0, 20, 20, 20);
        painel.add(painelAcoes, gbc);


        btnGerar.addActionListener(e -> {
            modelo.setRowCount(0);
            String tipoSelecionado = (String) cmbTipoRelatorio.getSelectedItem();


            if ("Doações Realizadas".equals(tipoSelecionado)) {
                modelo.addRow(new Object[]{"2026-11-19", "Doação", 42, "Doações coletadas este mês"});
                modelo.addRow(new Object[]{"2026-10-19", "Doação", 38, "Doações coletadas em outubro"});
            } else if ("Doadores Cadastrados".equals(tipoSelecionado)) {
                modelo.addRow(new Object[]{"2026-11-19", "Novo Doador", 15, "Novos doadores cadastrados"});
                modelo.addRow(new Object[]{"2026-10-19", "Novo Doador", 12, "Novos doadores em outubro"});
            } else if ("Triagens Realizadas".equals(tipoSelecionado)) {
                modelo.addRow(new Object[]{"2026-11-19", "Triagem", 50, "Triagens completas"});
                modelo.addRow(new Object[]{"2026-10-19", "Triagem", 45, "Triagens em outubro"});
            }
        });

        btnExportar.addActionListener(e -> {
            javax.swing.JOptionPane.showMessageDialog(this, "Relatório exportado com sucesso!", "Sucesso", javax.swing.JOptionPane.INFORMATION_MESSAGE);
        });

        btnImprimir.addActionListener(e -> {
            javax.swing.JOptionPane.showMessageDialog(this, "Iniciando impressão do relatório...", "Impressão", javax.swing.JOptionPane.INFORMATION_MESSAGE);
        });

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
            java.util.logging.Logger.getLogger(MenuFuncionarioView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MenuFuncionarioView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MenuFuncionarioView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MenuFuncionarioView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new MenuFuncionarioView().setVisible(true);
            }
        });
    }

    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenu jMenuCadastro;
    private javax.swing.JMenu jMenuDoações;
    private javax.swing.JMenu jMenuRelatorio;
    private javax.swing.JMenu jMenuSair;
    private javax.swing.JMenuItem jMenuItemCadastroFuncionario;
    private javax.swing.JMenuItem jMenuItemCadastroDoador;
    private javax.swing.JMenuItem jMenuItemConsultarDoador;
    private javax.swing.JMenuItem jMenuItemAgendamento;
    private javax.swing.JMenuItem jMenuItemTriagem;
    private javax.swing.JMenuItem jMenuItemRegistroDoacao;
    private javax.swing.JMenuItem jMenuItemHistoricoDoacao;
    private javax.swing.JMenuItem jMenuItemBuscaAtiva;
    private javax.swing.JMenuItem jMenuItemRelatorios;
    private javax.swing.JMenuItem jMenuItemLogout;
    private javax.swing.JSeparator jSeparator2;
}
