package br.edu.pucgoias.academia.view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import br.edu.pucgoias.academia.dao.AlunoDAO;
import br.edu.pucgoias.academia.model.Aluno;
import br.edu.pucgoias.academia.util.LanguageManager;

public class JanelaAluno extends JFrame implements LanguageChangeListener {
    private JTextField txtId;
    private JTextField txtNome;
    private JTextField txtCpf;
    private JTextField txtTelefone;
    private JComboBox<String> cbCriterio;
    private JTextField txtBusca;
    private JTable tabela;
    private DefaultTableModel modelo;
    private JTabbedPane tabbedPane;
    private JLabel lblId;
    private JLabel lblNome;
    private JLabel lblCpf;
    private JLabel lblTelefone;
    private JLabel lblCriterio;
    private JLabel lblBusca;
    private JButton btnSalvar;
    private JButton btnAtualizar;
    private JButton btnExcluir;
    private JButton btnLimpar;
    private JButton btnPesquisar;
    private JButton btnCarregar;
    private JButton btnSelecionar;

    public JanelaAluno() {
        setTitle("FitManager - Cadastro de Alunos");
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

        lblNome = new JLabel("Nome:");
        lblNome.setBounds(20, 60, 80, 25);
        painelFormulario.add(lblNome);

        txtNome = new JTextField();
        txtNome.setBounds(100, 60, 150, 25);
        painelFormulario.add(txtNome);

        lblCpf = new JLabel("CPF:");
        lblCpf.setBounds(20, 100, 80, 25);
        painelFormulario.add(lblCpf);

        txtCpf = new JTextField();
        txtCpf.setBounds(100, 100, 150, 25);
        painelFormulario.add(txtCpf);

        lblTelefone = new JLabel("Telefone:");
        lblTelefone.setBounds(20, 140, 80, 25);
        painelFormulario.add(lblTelefone);

        txtTelefone = new JTextField();
        txtTelefone.setBounds(100, 140, 150, 25);
        painelFormulario.add(txtTelefone);

        btnSalvar = new JButton("Salvar");
        btnSalvar.setBounds(20, 190, 100, 30);
        painelFormulario.add(btnSalvar);
        btnSalvar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                salvar();
            }
        });

        btnAtualizar = new JButton("Atualizar");
        btnAtualizar.setBounds(130, 190, 100, 30);
        painelFormulario.add(btnAtualizar);
        btnAtualizar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                atualizar();
            }
        });

        btnExcluir = new JButton("Excluir");
        btnExcluir.setBounds(240, 190, 100, 30);
        painelFormulario.add(btnExcluir);
        btnExcluir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                excluir();
            }
        });

        btnLimpar = new JButton("Limpar");
        btnLimpar.setBounds(350, 190, 100, 30);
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
        modelo.addColumn("Nome");
        modelo.addColumn("CPF");
        modelo.addColumn("Telefone");

        tabela = new JTable(modelo);
        JScrollPane scrollPane = new JScrollPane(tabela);
        scrollPane.setBounds(20, 80, 550, 200);
        painelTabela.add(scrollPane);

        lblCriterio = new JLabel("Critério:");
        lblCriterio.setBounds(20, 20, 80, 25);
        painelTabela.add(lblCriterio);

        cbCriterio = new JComboBox<>(new String[]{"ID", "Nome"});
        cbCriterio.setBounds(100, 20, 100, 25);
        painelTabela.add(cbCriterio);

        lblBusca = new JLabel("Buscar:");
        lblBusca.setBounds(220, 20, 80, 25);
        painelTabela.add(lblBusca);

        txtBusca = new JTextField();
        txtBusca.setBounds(300, 20, 150, 25);
        painelTabela.add(txtBusca);

        btnPesquisar = new JButton("Pesquisar");
        btnPesquisar.setBounds(460, 20, 110, 25);
        painelTabela.add(btnPesquisar);
        btnPesquisar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pesquisar();
            }
        });

        btnCarregar = new JButton("Carregar Todos");
        btnCarregar.setBounds(20, 300, 150, 30);
        painelTabela.add(btnCarregar);
        btnCarregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                carregarTabela();
            }
        });

        btnSelecionar = new JButton("Selecionar");
        btnSelecionar.setBounds(180, 300, 150, 30);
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
                LanguageManager.unregisterWindow(JanelaAluno.this);
            }
        });
    }

    @Override
    public void updateLanguage() {
        if (LanguageManager.isPortugues()) {
            setTitle("FitManager - Cadastro de Alunos");
            lblId.setText("ID:");
            lblNome.setText("Nome:");
            lblCpf.setText("CPF:");
            lblTelefone.setText("Telefone:");
            btnSalvar.setText("Salvar");
            btnAtualizar.setText("Atualizar");
            btnExcluir.setText("Excluir");
            btnLimpar.setText("Limpar");
            lblCriterio.setText("Critério:");
            lblBusca.setText("Buscar:");
            btnPesquisar.setText("Pesquisar");
            btnCarregar.setText("Carregar Todos");
            btnSelecionar.setText("Selecionar");
            tabbedPane.setTitleAt(0, "Formulário");
            tabbedPane.setTitleAt(1, "Listagem");
            modelo.setColumnIdentifiers(new Object[]{"ID", "Nome", "CPF", "Telefone"});
        } else {
            setTitle("FitManager - Student Registration");
            lblId.setText("ID:");
            lblNome.setText("Name:");
            lblCpf.setText("CPF:");
            lblTelefone.setText("Phone:");
            btnSalvar.setText("Save");
            btnAtualizar.setText("Update");
            btnExcluir.setText("Delete");
            btnLimpar.setText("Clear");
            lblCriterio.setText("Criterion:");
            lblBusca.setText("Search:");
            btnPesquisar.setText("Search");
            btnCarregar.setText("Load All");
            btnSelecionar.setText("Select");
            tabbedPane.setTitleAt(0, "Form");
            tabbedPane.setTitleAt(1, "Listing");
            modelo.setColumnIdentifiers(new Object[]{"ID", "Name", "CPF", "Phone"});
        }
    }

    private void salvar() {
        try {
            String nome = txtNome.getText();
            String cpf = txtCpf.getText();
            String telefone = txtTelefone.getText();
            Aluno a = new Aluno();
            a.setNome(nome);
            a.setCpf(cpf);
            a.setTelefone(telefone);
            AlunoDAO dao = new AlunoDAO();
            if (dao.inserir(a)) {
                JOptionPane.showMessageDialog(null, "Aluno salvo com sucesso!");
                limpar();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao salvar: " + e.getMessage());
        }
    }

    private void atualizar() {
        try {
            int id = Integer.parseInt(txtId.getText());
            String nome = txtNome.getText();
            String cpf = txtCpf.getText();
            String telefone = txtTelefone.getText();
            Aluno a = new Aluno(id, nome, cpf, telefone);
            AlunoDAO dao = new AlunoDAO();
            dao.atualizar(a);
            JOptionPane.showMessageDialog(null, "Aluno atualizado com sucesso!");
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
            AlunoDAO dao = new AlunoDAO();
            dao.excluir(id);
            JOptionPane.showMessageDialog(null, "Aluno excluído com sucesso!");
            limpar();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "ID inválido!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao excluir: " + e.getMessage());
        }
    }

    private void limpar() {
        txtId.setText("");
        txtNome.setText("");
        txtCpf.setText("");
        txtTelefone.setText("");
    }

    private void pesquisar() {
        modelo.setRowCount(0);
        String criterio = (String) cbCriterio.getSelectedItem();
        String valor = txtBusca.getText();
        AlunoDAO dao = new AlunoDAO();
        List<Aluno> lista = dao.pesquisarComplexa(criterio, valor);
        for (Aluno a : lista) {
            modelo.addRow(new Object[]{a.getIdAluno(), a.getNome(), a.getCpf(), a.getTelefone()});
        }
    }

    private void carregarTabela() {
        modelo.setRowCount(0);
        AlunoDAO dao = new AlunoDAO();
        List<List> lista = dao.listarTodos();
        for (List linha : lista) {
            modelo.addRow(linha.toArray());
        }
    }

    private void selecionar() {
        int linha = tabela.getSelectedRow();
        if (linha >= 0) {
            txtId.setText(modelo.getValueAt(linha, 0).toString());
            txtNome.setText(modelo.getValueAt(linha, 1).toString());
            txtCpf.setText(modelo.getValueAt(linha, 2).toString());
            txtTelefone.setText(modelo.getValueAt(linha, 3).toString());
            tabbedPane.setSelectedIndex(0);
        }
    }
}
