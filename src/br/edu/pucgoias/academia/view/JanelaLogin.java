package br.edu.pucgoias.academia.view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import br.edu.pucgoias.academia.dao.UsuarioDAO;
import br.edu.pucgoias.academia.util.LanguageManager;

public class JanelaLogin extends JFrame implements LanguageChangeListener {
    private JTextField txtLogin;
    private JPasswordField txtSenha;
    private JButton btnEntrar;
    private JLabel lblLogin;
    private JLabel lblSenha;

    public JanelaLogin() {
        setTitle("FitManager - Login");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        lblLogin = new JLabel("Login:");
        lblLogin.setBounds(20, 20, 80, 25);
        add(lblLogin);

        txtLogin = new JTextField();
        txtLogin.setBounds(100, 20, 150, 25);
        add(txtLogin);

        lblSenha = new JLabel("Senha:");
        lblSenha.setBounds(20, 60, 80, 25);
        add(lblSenha);

        txtSenha = new JPasswordField();
        txtSenha.setBounds(100, 60, 150, 25);
        add(txtSenha);

        btnEntrar = new JButton("Entrar");
        btnEntrar.setBounds(100, 100, 150, 30);
        add(btnEntrar);

        btnEntrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String login = txtLogin.getText();
                String senha = new String(txtSenha.getPassword());
                UsuarioDAO dao = new UsuarioDAO();
                if (dao.validarLogin(login, senha)) {
                    dispose();
                    new JanelaMenu().setVisible(true);
                } else {
                    if (LanguageManager.isPortugues()) {
                        JOptionPane.showMessageDialog(null, "Login ou senha inválidos!");
                    } else {
                        JOptionPane.showMessageDialog(null, "Invalid login or password!");
                    }
                }
            }
        });
        
        LanguageManager.registerWindow(this);
        updateLanguage();
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                LanguageManager.unregisterWindow(JanelaLogin.this);
            }
        });
    }

    @Override
    public void updateLanguage() {
        if (LanguageManager.isPortugues()) {
            setTitle("FitManager - Login");
            lblLogin.setText("Login:");
            lblSenha.setText("Senha:");
            btnEntrar.setText("Entrar");
        } else {
            setTitle("FitManager - Login");
            lblLogin.setText("Login:");
            lblSenha.setText("Password:");
            btnEntrar.setText("Enter");
        }
    }

    public static void main(String[] args) {
        new JanelaLogin().setVisible(true);
    }
}
