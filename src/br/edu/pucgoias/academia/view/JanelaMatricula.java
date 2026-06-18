package br.edu.pucgoias.academia.view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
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
import br.edu.pucgoias.academia.dao.MatriculaDAO;
import br.edu.pucgoias.academia.model.Aluno;
import br.edu.pucgoias.academia.model.Matricula;
import br.edu.pucgoias.academia.util.LanguageManager;

public class JanelaMatricula extends JFrame implements LanguageChangeListener {
    private JTextField txtId;
    private JTextField txtDataInicio;
    private JComboBox<Aluno> cbAluno;
    private JComboBox<String> cbPlano;
    private JTextField txtValor;
    private JTable tabela;
    private DefaultTableModel modelo;
    private JTabbedPane tabbedPane;
    private JLabel lblId;
    private JLabel lblDataInicio;
    private JLabel lblAluno;
    private JLabel lblPlano;
    private JLabel lblValor;
    private JButton btnSalvar;
    private JButton btnAtualizar;
    private JButton btnExcluir;
    private JButton btnLimpar;
    private JButton btnCarregar;
    private JButton btnSelecionar;

    public JanelaMatricula() {
        setTitle("FitManager - Cadastro de Matrículas");
        setSize(700, 500);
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

        lblDataInicio = new JLabel("Data Início:");
        lblDataInicio.setBounds(20, 60, 100, 25);
        painelFormulario.add(lblDataInicio);

        txtDataInicio = new JTextField();
        txtDataInicio.setBounds(120, 60, 150, 25);
        painelFormulario.add(txtDataInicio);

        lblAluno = new JLabel("Aluno:");
        lblAluno.setBounds(20, 100, 80, 25);
        painelFormulario.add(lblAluno);

        cbAluno = new JComboBox<>();
        cbAluno.setBounds(100, 100, 250, 25);
        carregarAlunos();
        painelFormulario.add(cbAluno);

        lblPlano = new JLabel("Plano:");
        lblPlano.setBounds(20, 140, 80, 25);
        painelFormulario.add(lblPlano);

        cbPlano = new JComboBox<>(new String[]{"Mensal", "Trimestral", "Anual"});
        cbPlano.setBounds(100, 140, 150, 25);
        painelFormulario.add(cbPlano);

        lblValor = new JLabel("Valor:");
        lblValor.setBounds(20, 180, 80, 25);
        painelFormulario.add(lblValor);

        txtValor = new JTextField();
        txtValor.setBounds(100, 180, 150, 25);
        txtValor.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c) && c != '.' && c != ',') {
                    e.consume();
                }
            }
        });
        painelFormulario.add(txtValor);

        btnSalvar = new JButton("Salvar");
        btnSalvar.setBounds(20, 230, 100, 30);
        painelFormulario.add(btnSalvar);
        btnSalvar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                salvar();
            }
        });

        btnAtualizar = new JButton("Atualizar");
        btnAtualizar.setBounds(130, 230, 100, 30);
        painelFormulario.add(btnAtualizar);
        btnAtualizar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                atualizar();
            }
        });

        btnExcluir = new JButton("Excluir");
        btnExcluir.setBounds(240, 230, 100, 30);
        painelFormulario.add(btnExcluir);
        btnExcluir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                excluir();
            }
        });

        btnLimpar = new JButton("Limpar");
        btnLimpar.setBounds(350, 230, 100, 30);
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
        modelo.addColumn("Data Início");
        modelo.addColumn("Plano");
        modelo.addColumn("Valor");
        modelo.addColumn("Aluno");

        tabela = new JTable(modelo);
        JScrollPane scrollPane = new JScrollPane(tabela);
        scrollPane.setBounds(20, 20, 650, 300);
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
                LanguageManager.unregisterWindow(JanelaMatricula.this);
            }
        });
    }

    @Override
    public void updateLanguage() {
        if (LanguageManager.isPortugues()) {
            setTitle("FitManager - Cadastro de Matrículas");
            lblId.setText("ID:");
            lblDataInicio.setText("Data Início:");
            lblAluno.setText("Aluno:");
            lblPlano.setText("Plano:");
            lblValor.setText("Valor:");
            btnSalvar.setText("Salvar");
            btnAtualizar.setText("Atualizar");
            btnExcluir.setText("Excluir");
            btnLimpar.setText("Limpar");
            btnCarregar.setText("Carregar");
            btnSelecionar.setText("Selecionar");
            tabbedPane.setTitleAt(0, "Formulário");
            tabbedPane.setTitleAt(1, "Listagem");
            modelo.setColumnIdentifiers(new Object[]{"ID", "Data Início", "Plano", "Valor", "Aluno"});
            cbPlano.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"Mensal", "Trimestral", "Anual"}));
        } else {
            setTitle("FitManager - Enrollment Registration");
            lblId.setText("ID:");
            lblDataInicio.setText("Start Date:");
            lblAluno.setText("Student:");
            lblPlano.setText("Plan:");
            lblValor.setText("Value:");
            btnSalvar.setText("Save");
            btnAtualizar.setText("Update");
            btnExcluir.setText("Delete");
            btnLimpar.setText("Clear");
            btnCarregar.setText("Load");
            btnSelecionar.setText("Select");
            tabbedPane.setTitleAt(0, "Form");
            tabbedPane.setTitleAt(1, "Listing");
            modelo.setColumnIdentifiers(new Object[]{"ID", "Start Date", "Plan", "Value", "Student"});
            cbPlano.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"Monthly", "Quarterly", "Annual"}));
        }
    }

    private void carregarAlunos() {
        AlunoDAO dao = new AlunoDAO();
        List<List> lista = dao.listarTodos();
        for (List linha : lista) {
            Aluno a = new Aluno();
            a.setIdAluno((Integer) linha.get(0));
            a.setNome((String) linha.get(1));
            a.setCpf((String) linha.get(2));
            a.setTelefone((String) linha.get(3));
            cbAluno.addItem(a);
        }
    }

    private void salvar() {
        try {
            String dataInicio = txtDataInicio.getText();
            String plano = (String) cbPlano.getSelectedItem();
            String valorStr = txtValor.getText().replace(',', '.');
            double valor = Double.parseDouble(valorStr);
            Aluno aluno = (Aluno) cbAluno.getSelectedItem();
            Matricula m = new Matricula();
            m.setDataInicio(dataInicio);
            m.setPlano(plano);
            m.setValor(valor);
            m.setAluno(aluno);
            MatriculaDAO dao = new MatriculaDAO();
            if (dao.inserir(m)) {
                JOptionPane.showMessageDialog(null, "Matrícula salva com sucesso!");
                limpar();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Valor inválido!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao salvar: " + e.getMessage());
        }
    }

    private void atualizar() {
        try {
            int id = Integer.parseInt(txtId.getText());
            String dataInicio = txtDataInicio.getText();
            String plano = (String) cbPlano.getSelectedItem();
            String valorStr = txtValor.getText().replace(',', '.');
            double valor = Double.parseDouble(valorStr);
            Aluno aluno = (Aluno) cbAluno.getSelectedItem();
            Matricula m = new Matricula(id, dataInicio, plano, valor, aluno);
            MatriculaDAO dao = new MatriculaDAO();
            dao.atualizar(m);
            JOptionPane.showMessageDialog(null, "Matrícula atualizada com sucesso!");
            limpar();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "ID ou valor inválido!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao atualizar: " + e.getMessage());
        }
    }

    private void excluir() {
        try {
            int id = Integer.parseInt(txtId.getText());
            MatriculaDAO dao = new MatriculaDAO();
            dao.excluir(id);
            JOptionPane.showMessageDialog(null, "Matrícula excluída com sucesso!");
            limpar();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "ID inválido!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao excluir: " + e.getMessage());
        }
    }

    private void limpar() {
        txtId.setText("");
        txtDataInicio.setText("");
        txtValor.setText("");
        cbPlano.setSelectedIndex(0);
    }

    private void carregarTabela() {
        modelo.setRowCount(0);
        MatriculaDAO dao = new MatriculaDAO();
        List<Matricula> lista = dao.listarOrdenado("nome");
        for (Matricula m : lista) {
            modelo.addRow(new Object[]{m.getIdMatricula(), m.getDataInicio(), m.getPlano(), m.getValor(), m.getAluno().getNome()});
        }
    }

    private void selecionar() {
        int linha = tabela.getSelectedRow();
        if (linha >= 0) {
            txtId.setText(modelo.getValueAt(linha, 0).toString());
            txtDataInicio.setText(modelo.getValueAt(linha, 1).toString());
            cbPlano.setSelectedItem(modelo.getValueAt(linha, 2).toString());
            txtValor.setText(modelo.getValueAt(linha, 3).toString());
            String nomeAluno = modelo.getValueAt(linha, 4).toString();
            for (int i = 0; i < cbAluno.getItemCount(); i++) {
                if (cbAluno.getItemAt(i).getNome().equals(nomeAluno)) {
                    cbAluno.setSelectedIndex(i);
                    break;
                }
            }
            tabbedPane.setSelectedIndex(0);
        }
    }
}
