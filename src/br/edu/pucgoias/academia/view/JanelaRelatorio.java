package br.edu.pucgoias.academia.view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import br.edu.pucgoias.academia.dao.MatriculaDAO;
import br.edu.pucgoias.academia.model.Matricula;
import br.edu.pucgoias.academia.util.LanguageManager;

public class JanelaRelatorio extends JFrame implements LanguageChangeListener {
    private JRadioButton rbNome;
    private JRadioButton rbPlano;
    private JTable tabela;
    private DefaultTableModel modelo;
    private JLabel lblOrdenacao;
    private JButton btnAtualizar;
    private JButton btnFechar;

    public JanelaRelatorio() {
        setTitle("FitManager - Relatório de Matrículas");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        lblOrdenacao = new JLabel("Ordenar por:");
        lblOrdenacao.setBounds(20, 20, 100, 25);
        add(lblOrdenacao);

        rbNome = new JRadioButton("Nome");
        rbNome.setBounds(120, 20, 80, 25);
        rbNome.setSelected(true);
        add(rbNome);
        rbNome.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                atualizarTabela("nome");
            }
        });

        rbPlano = new JRadioButton("Plano");
        rbPlano.setBounds(210, 20, 80, 25);
        add(rbPlano);
        rbPlano.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                atualizarTabela("plano");
            }
        });

        ButtonGroup group = new ButtonGroup();
        group.add(rbNome);
        group.add(rbPlano);

        modelo = new DefaultTableModel();
        modelo.addColumn("ID Matrícula");
        modelo.addColumn("Data Início");
        modelo.addColumn("Plano");
        modelo.addColumn("Valor");
        modelo.addColumn("ID Aluno");
        modelo.addColumn("Nome Aluno");
        modelo.addColumn("CPF");
        modelo.addColumn("Telefone");

        tabela = new JTable(modelo);
        JScrollPane scrollPane = new JScrollPane(tabela);
        scrollPane.setBounds(20, 60, 650, 350);
        add(scrollPane);

        btnAtualizar = new JButton("Atualizar");
        btnAtualizar.setBounds(20, 430, 150, 30);
        add(btnAtualizar);
        btnAtualizar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (rbNome.isSelected()) {
                    atualizarTabela("nome");
                } else {
                    atualizarTabela("plano");
                }
            }
        });

        btnFechar = new JButton("Fechar");
        btnFechar.setBounds(180, 430, 150, 30);
        add(btnFechar);
        btnFechar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        atualizarTabela("nome");
        
        LanguageManager.registerWindow(this);
        updateLanguage();
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                LanguageManager.unregisterWindow(JanelaRelatorio.this);
            }
        });
    }

    @Override
    public void updateLanguage() {
        if (LanguageManager.isPortugues()) {
            setTitle("FitManager - Relatório de Matrículas");
            lblOrdenacao.setText("Ordenar por:");
            rbNome.setText("Nome");
            rbPlano.setText("Plano");
            btnAtualizar.setText("Atualizar");
            btnFechar.setText("Fechar");
            modelo.setColumnIdentifiers(new Object[]{"ID Matrícula", "Data Início", "Plano", "Valor", "ID Aluno", "Nome Aluno", "CPF", "Telefone"});
        } else {
            setTitle("FitManager - Enrollment Report");
            lblOrdenacao.setText("Sort by:");
            rbNome.setText("Name");
            rbPlano.setText("Plan");
            btnAtualizar.setText("Update");
            btnFechar.setText("Close");
            modelo.setColumnIdentifiers(new Object[]{"Enrollment ID", "Start Date", "Plan", "Value", "Student ID", "Student Name", "CPF", "Phone"});
        }
        atualizarTabela(rbNome.isSelected() ? "nome" : "plano");
    }

    private void atualizarTabela(String campo) {
        modelo.setRowCount(0);
        MatriculaDAO dao = new MatriculaDAO();
        List<Matricula> lista = dao.listarOrdenado(campo);
        for (Matricula m : lista) {
            modelo.addRow(new Object[]{
                m.getIdMatricula(),
                m.getDataInicio(),
                m.getPlano(),
                m.getValor(),
                m.getAluno().getIdAluno(),
                m.getAluno().getNome(),
                m.getAluno().getCpf(),
                m.getAluno().getTelefone()
            });
        }
    }
}
