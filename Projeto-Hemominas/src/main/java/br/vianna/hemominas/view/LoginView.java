
package br.vianna.hemominas.view;

/**
 * @author 
 */
public class LoginView extends javax.swing.JPanel {

  
    public LoginView() {
        initComponents();
        configurarAparencia();
    }

 
    @SuppressWarnings("unchecked")
   
    private void initComponents() {

        jLabelTitulo = new javax.swing.JLabel();
        jLabelSubtitulo = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jLabelBoasVindas = new javax.swing.JLabel();
        jLabelUsuario = new javax.swing.JLabel();
        jTextFieldUsuario = new javax.swing.JTextField();
        jLabelSenha = new javax.swing.JLabel();
        jPasswordFieldSenha = new javax.swing.JPasswordField();
        jCheckBoxLembrar = new javax.swing.JCheckBox();
        jLabelMostrarSenha = new javax.swing.JLabel();
        jButtonEntrar = new javax.swing.JButton();
        jLabelMensagem = new javax.swing.JLabel();
        jLabelRodape = new javax.swing.JLabel();

        jLabelTitulo.setFont(new java.awt.Font("SansSerif", 1, 32)); 
        jLabelTitulo.setForeground(new java.awt.Color(198, 40, 40)); 
        jLabelTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelTitulo.setText("HEMOMINAS");

        jLabelSubtitulo.setFont(new java.awt.Font("SansSerif", 0, 12));
        jLabelSubtitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelSubtitulo.setText("Sistema de Gestão de Doações de Sangue");

        jLabelBoasVindas.setFont(new java.awt.Font("SansSerif", 0, 13)); 
        jLabelBoasVindas.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelBoasVindas.setText("Bem-vindo! Entre com suas credenciais.");

        jLabelUsuario.setFont(new java.awt.Font("SansSerif", 0, 12));
        jLabelUsuario.setText("Usuário:");

        jTextFieldUsuario.setFont(new java.awt.Font("SansSerif", 0, 11)); 

        jLabelSenha.setFont(new java.awt.Font("SansSerif", 0, 12)); 
        jLabelSenha.setText("Senha:");

        jPasswordFieldSenha.setFont(new java.awt.Font("SansSerif", 0, 11)); 

        jCheckBoxLembrar.setFont(new java.awt.Font("SansSerif", 0, 11)); 
        jCheckBoxLembrar.setText("Lembrar-me");

        jLabelMostrarSenha.setFont(new java.awt.Font("SansSerif", 0, 11)); 
        jLabelMostrarSenha.setText("Mostrar senha");

        jButtonEntrar.setFont(new java.awt.Font("SansSerif", 1, 12)); 
        jButtonEntrar.setText("Entrar");

        jLabelMensagem.setFont(new java.awt.Font("SansSerif", 0, 11));
        jLabelMensagem.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelMensagem.setText(" ");

        jLabelRodape.setFont(new java.awt.Font("SansSerif", 2, 10)); 
        jLabelRodape.setText("Doe sangue. Salve vidas.");
        jLabelRodape.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabelTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabelSubtitulo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jSeparator1)
                    .addComponent(jLabelBoasVindas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabelMensagem, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabelRodape, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabelSenha)
                                    .addComponent(jLabelUsuario))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jTextFieldUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jPasswordFieldSenha, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(jCheckBoxLembrar)
                                .addGap(40, 40, 40)
                                .addComponent(jLabelMostrarSenha)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(0, 60, Short.MAX_VALUE)
                                .addComponent(jButtonEntrar, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabelTitulo)
                .addGap(3, 3, 3)
                .addComponent(jLabelSubtitulo)
                .addGap(8, 8, 8)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 1, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(jLabelBoasVindas)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelUsuario)
                    .addComponent(jTextFieldUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelSenha)
                    .addComponent(jPasswordFieldSenha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jCheckBoxLembrar)
                    .addComponent(jLabelMostrarSenha))
                .addGap(15, 15, 15)
                .addComponent(jButtonEntrar, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jLabelMensagem)
                .addGap(10, 10, 10)
                .addComponent(jLabelRodape)
                .addGap(10, 10, 10))
        );
    }

    private void configurarAparencia() {
        this.setBackground(new java.awt.Color(245, 246, 250));
        this.setPreferredSize(new java.awt.Dimension(520, 420));
    }

    /**
     * @return
     */
    public String getUsuario() {
        return jTextFieldUsuario.getText().trim();
    }

    /**
     * @return 
     */
    public char[] getSenha() {
        return jPasswordFieldSenha.getPassword();
    }

    /**
     * @return 
     */
    public boolean isLembrar() {
        return jCheckBoxLembrar.isSelected();
    }

    /**
     * @param usuario 
     */
    public void setUsuario(String usuario) {
        jTextFieldUsuario.setText(usuario);
    }

    /**
     * @param lembrar 
     */
    public void setLembrar(boolean lembrar) {
        jCheckBoxLembrar.setSelected(lembrar);
    }

    /**
     * @param mensagem 
     * @param erro 
     */
    public void exibirMensagem(String mensagem, boolean erro) {
        jLabelMensagem.setText(mensagem);
        if (erro) {
            jLabelMensagem.setForeground(new java.awt.Color(198, 40, 40));
        } else {
            jLabelMensagem.setForeground(new java.awt.Color(76, 175, 80));
        }
    }

    public void limparCampos() {
        jTextFieldUsuario.setText("");
        jPasswordFieldSenha.setText("");
        jCheckBoxLembrar.setSelected(false);
        jLabelMensagem.setText(" ");
        jTextFieldUsuario.requestFocus();
    }

    /**
     * @param habilitado 
     */
    public void setHabilitado(boolean habilitado) {
        jTextFieldUsuario.setEnabled(habilitado);
        jPasswordFieldSenha.setEnabled(habilitado);
        jCheckBoxLembrar.setEnabled(habilitado);
        jLabelMostrarSenha.setEnabled(habilitado);
        jButtonEntrar.setEnabled(habilitado);
    }

    /**
     * @param mostrar
     */
    public void mostrarSenha(boolean mostrar) {
        if (mostrar) {
            jPasswordFieldSenha.setEchoChar((char) 0); 
            jLabelMostrarSenha.setText("Ocultar senha");
        } else {
            jPasswordFieldSenha.setEchoChar('•'); 
            jLabelMostrarSenha.setText("Mostrar senha");
        }
    }

    /**
     * @param listener
     */
    public void adicionarActionListenerBotaoEntrar(java.awt.event.ActionListener listener) {
        jButtonEntrar.addActionListener(listener);
    }

    /**
     * @param listener 
     */
    public void adicionarMouseListenerMostrarSenha(java.awt.event.MouseListener listener) {
        jLabelMostrarSenha.addMouseListener(listener);
    }

    private javax.swing.JButton jButtonEntrar;
    private javax.swing.JCheckBox jCheckBoxLembrar;
    private javax.swing.JLabel jLabelBoasVindas;
    private javax.swing.JLabel jLabelMensagem;
    private javax.swing.JLabel jLabelMostrarSenha;
    private javax.swing.JLabel jLabelRodape;
    private javax.swing.JLabel jLabelSenha;
    private javax.swing.JLabel jLabelSubtitulo;
    private javax.swing.JLabel jLabelTitulo;
    private javax.swing.JLabel jLabelUsuario;
    private javax.swing.JPasswordField jPasswordFieldSenha;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTextField jTextFieldUsuario;
    
    /**
     * @param args 
     */
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                criarTelaLoginView();
            }
        });
    }

    
    private static void criarTelaLoginView() {
        javax.swing.JFrame frame = new javax.swing.JFrame("Hemominas - Login");
        LoginView loginView = new LoginView();
        frame.add(loginView);
        frame.setDefaultCloseOperation(javax.swing.JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setVisible(true);
        
      
        new br.vianna.hemominas.controller.LoginController(frame, loginView);
    }
}
