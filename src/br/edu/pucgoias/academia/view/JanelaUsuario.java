package br.edu.pucgoias.academia.view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import br.edu.pucgoias.academia.dao.UsuarioDAO;
import br.edu.pucgoias.academia.model.Usuario;
import br.edu.pucgoias.academia.util.LanguageManager;

public class JanelaUsuario extends JFrame implements LanguageChangeListener {
    private JTextField txtId;
    private JTextField txtLogin;
    private JPasswordField txtSenha;
    private JTable tabela;
    private DefaultTableModel modelo;
    private JTabbedPane tabbedPane;
    private JLabel lblId;
    private JLabel lblLogin;
    private JLabel lblSenha;
    private JButton btnSalvar;
    private JButton btnAtualizar;
    private JButton btnExcluir;
    private JButton btnLimpar;
    private JButton btnCarregar;
    private JButton btnSelecionar;

    public JanelaUsuario() {
        setTitle("FitManager - Cadastro de Usuários");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        tabbedPane = new JTabbedPane();

        JPanel painelFormulario = new JPanel();
        painelFormulario.setLayout(null);

        lblId = new JLabel("ID:");
        lblId.setBounds(20, 20, 80, 25);
        painelFormulario.add(lblId);

        txtId = new JTextField();
        txtId.setBounds(100, 20, 150, 25);
        txtId.setEditable(false);
        painelFormulario.add(txtId);

        lblLogin = new JLabel("Login:");
        lblLogin.setBounds(20, 60, 80, 25);
        painelFormulario.add(lblLogin);

        txtLogin = new JTextField();
        txtLogin.setBounds(100, 60, 150, 25);
        painelFormulario.add(txtLogin);

        lblSenha = new JLabel("Senha:");
        lblSenha.setBounds(20, 100, 80, 25);
        painelFormulario.add(lblSenha);

        txtSenha = new JPasswordField();
        txtSenha.setBounds(100, 100, 150, 25);
        painelFormulario.add(txtSenha);

        btnSalvar = new JButton("Salvar");
        btnSalvar.setBounds(20, 150, 100, 30);
        painelFormulario.add(btnSalvar);
        btnSalvar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                salvar();
            }
        });

        btnAtualizar = new JButton("Atualizar");
        btnAtualizar.setBounds(130, 150, 100, 30);
        painelFormulario.add(btnAtualizar);
        btnAtualizar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                atualizar();
            }
        });

        btnExcluir = new JButton("Excluir");
        btnExcluir.setBounds(240, 150, 100, 30);
        painelFormulario.add(btnExcluir);
        btnExcluir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                excluir();
            }
        });

        btnLimpar = new JButton("Limpar");
        btnLimpar.setBounds(350, 150, 100, 30);
        painelFormulario.add(btnLimpar);
        btnLimpar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                limpar();
            }
        });

        tabbedPane.addTab("Formulário", painelFormulario);

        JPanel painelTabela = new JPanel();
        painelTabela.setLayout(null);

        modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Login");
        modelo.addColumn("Senha");

        tabela = new JTable(modelo);
        JScrollPane scrollPane = new JScrollPane(tabela);
        scrollPane.setBounds(20, 20, 550, 300);
        painelTabela.add(scrollPane);

        btnCarregar = new JButton("Carregar");
        btnCarregar.setBounds(20, 340, 150, 30);
        painelTabela.add(btnCarregar);
        btnCarregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                carregarTabela();
            }
        });

        btnSelecionar = new JButton("Selecionar");
        btnSelecionar.setBounds(180, 340, 150, 30);
        painelTabela.add(btnSelecionar);
        btnSelecionar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                selecionar();
            }
        });

        tabbedPane.addTab("Listagem", painelTabela);

        add(tabbedPane);
        
        LanguageManager.registerWindow(this);
        updateLanguage();
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                LanguageManager.unregisterWindow(JanelaUsuario.this);
            }
        });
    }

    @Override
    public void updateLanguage() {
        if (LanguageManager.isPortugues()) {
            setTitle("FitManager - Cadastro de Usuários");
            lblId.setText("ID:");
            lblLogin.setText("Login:");
            lblSenha.setText("Senha:");
            btnSalvar.setText("Salvar");
            btnAtualizar.setText("Atualizar");
            btnExcluir.setText("Excluir");
            btnLimpar.setText("Limpar");
            btnCarregar.setText("Carregar");
            btnSelecionar.setText("Selecionar");
            tabbedPane.setTitleAt(0, "Formulário");
            tabbedPane.setTitleAt(1, "Listagem");
            modelo.setColumnIdentifiers(new Object[]{"ID", "Login", "Senha"});
        } else {
            setTitle("FitManager - User Registration");
            lblId.setText("ID:");
            lblLogin.setText("Login:");
            lblSenha.setText("Password:");
            btnSalvar.setText("Save");
            btnAtualizar.setText("Update");
            btnExcluir.setText("Delete");
            btnLimpar.setText("Clear");
            btnCarregar.setText("Load");
            btnSelecionar.setText("Select");
            tabbedPane.setTitleAt(0, "Form");
            tabbedPane.setTitleAt(1, "Listing");
            modelo.setColumnIdentifiers(new Object[]{"ID", "Login", "Password"});
        }
    }

    private void salvar() {
        try {
            String login = txtLogin.getText();
            String senha = new String(txtSenha.getPassword());
            Usuario u = new Usuario();
            u.setLogin(login);
            u.setSenha(senha);
            UsuarioDAO dao = new UsuarioDAO();
            if (dao.inserir(u)) {
                JOptionPane.showMessageDialog(null, "Usuário salvo com sucesso!");
                limpar();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao salvar: " + e.getMessage());
        }
    }

    private void atualizar() {
        try {
            int id = Integer.parseInt(txtId.getText());
            String login = txtLogin.getText();
            String senha = new String(txtSenha.getPassword());
            Usuario u = new Usuario(id, login, senha);
            UsuarioDAO dao = new UsuarioDAO();
            dao.atualizar(u);
            JOptionPane.showMessageDialog(null, "Usuário atualizado com sucesso!");
            limpar();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "ID inválido!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao atualizar: " + e.getMessage());
        }
    }

    private void excluir() {
        try {
            int id = Integer.parseInt(txtId.getText());
            UsuarioDAO dao = new UsuarioDAO();
            dao.excluir(id);
            JOptionPane.showMessageDialog(null, "Usuário excluído com sucesso!");
            limpar();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "ID inválido!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao excluir: " + e.getMessage());
        }
    }

    private void limpar() {
        txtId.setText("");
        txtLogin.setText("");
        txtSenha.setText("");
    }

    private void carregarTabela() {
        modelo.setRowCount(0);
        UsuarioDAO dao = new UsuarioDAO();
        List<Usuario> lista = dao.listarTodos();
        for (Usuario u : lista) {
            modelo.addRow(new Object[]{u.getIdUsuario(), u.getLogin(), u.getSenha()});
        }
    }

    private void selecionar() {
        int linha = tabela.getSelectedRow();
        if (linha >= 0) {
            txtId.setText(modelo.getValueAt(linha, 0).toString());
            txtLogin.setText(modelo.getValueAt(linha, 1).toString());
            txtSenha.setText(modelo.getValueAt(linha, 2).toString());
            tabbedPane.setSelectedIndex(0);
        }
    }
}
