package view;

import controller.SupermercadoController;
import model.Usuario;
import javax.swing.*;
import java.awt.event.ActionEvent;

public class TelaLogin extends JFrame {
    private JTextField txtNome, txtCpf;
    private SupermercadoController controller = new SupermercadoController();

    public TelaLogin() {
        setTitle("Login do Sistema"); 
        setSize(387, 276);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);
        setLocationRelativeTo(null); // Centraliza a janela na tela

        JLabel lblNome = new JLabel("Nome:"); lblNome.setBounds(30, 30, 80, 25); getContentPane().add(lblNome);
        txtNome = new JTextField(); txtNome.setBounds(90, 30, 160, 25); getContentPane().add(txtNome);

        JLabel lblCpf = new JLabel("CPF:"); lblCpf.setBounds(30, 65, 80, 25); getContentPane().add(lblCpf);
        txtCpf = new JTextField(); txtCpf.setBounds(90, 65, 160, 25); getContentPane().add(txtCpf);

        JButton btnLogin = new JButton("Entrar"); btnLogin.setBounds(30, 135, 100, 30); getContentPane().add(btnLogin);
        JButton btnCadastrar = new JButton("Se - Cadastrar"); btnCadastrar.setBounds(200, 135, 118, 30); getContentPane().add(btnCadastrar);

        btnLogin.addActionListener((ActionEvent e) -> {
            Usuario u = controller.login(txtNome.getText(), txtCpf.getText());
            if (u != null) {
                if (u.isAdmin()) {
                    new TelaCadastroProdutos(u).setVisible(true); 
                } else {
                    new TelaCompra(u).setVisible(true); 
                }
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Usuário ou CPF incorretos!"); 
            }
        });

        btnCadastrar.addActionListener(e -> {
            new TelaCadastroUsuario().setVisible(true); 
            dispose();
        });
    }
}