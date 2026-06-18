package br.edu.pucgoias.academia.view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;

import br.edu.pucgoias.academia.util.LanguageManager;

public class JanelaMenu extends JFrame implements LanguageChangeListener {
    private JMenu menuCadastros;
    private JMenu menuRelatorios;
    private JMenu menuConfig;
    private JMenuItem itemUsuarios;
    private JMenuItem itemAlunos;
    private JMenuItem itemMatriculas;
    private JMenuItem itemRelatorio;
    private JMenuItem itemIdioma;
    private JButton btnUsuarios;
    private JButton btnAlunos;
    private JButton btnMatriculas;
    private JButton btnRelatorio;
    private JButton btnIdioma;

    public JanelaMenu() {
        setTitle("FitManager - Menu Principal");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JMenuBar menuBar = new JMenuBar();
        setJMenuBar(menuBar);

        menuCadastros = new JMenu("Cadastros");
        menuBar.add(menuCadastros);

        itemUsuarios = new JMenuItem("Usuários");
        menuCadastros.add(itemUsuarios);
        itemUsuarios.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new JanelaUsuario().setVisible(true);
            }
        });

        itemAlunos = new JMenuItem("Alunos");
        menuCadastros.add(itemAlunos);
        itemAlunos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new JanelaAluno().setVisible(true);
            }
        });

        itemMatriculas = new JMenuItem("Matrículas");
        menuCadastros.add(itemMatriculas);
        itemMatriculas.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new JanelaMatricula().setVisible(true);
            }
        });

        menuRelatorios = new JMenu("Relatórios");
        menuBar.add(menuRelatorios);

        itemRelatorio = new JMenuItem("Relatório de Matrículas");
        menuRelatorios.add(itemRelatorio);
        itemRelatorio.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new JanelaRelatorio().setVisible(true);
            }
        });

        menuConfig = new JMenu("Configurações");
        menuBar.add(menuConfig);

        itemIdioma = new JMenuItem("Configurar Idioma");
        menuConfig.add(itemIdioma);
        itemIdioma.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                LanguageManager.toggleLanguage();
            }
        });

        btnUsuarios = new JButton("Usuários");
        btnUsuarios.setBounds(50, 50, 150, 40);
        add(btnUsuarios);
        btnUsuarios.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new JanelaUsuario().setVisible(true);
            }
        });

        btnAlunos = new JButton("Alunos");
        btnAlunos.setBounds(220, 50, 150, 40);
        add(btnAlunos);
        btnAlunos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new JanelaAluno().setVisible(true);
            }
        });

        btnMatriculas = new JButton("Matrículas");
        btnMatriculas.setBounds(390, 50, 150, 40);
        add(btnMatriculas);
        btnMatriculas.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new JanelaMatricula().setVisible(true);
            }
        });

        btnRelatorio = new JButton("Relatórios");
        btnRelatorio.setBounds(50, 120, 150, 40);
        add(btnRelatorio);
        btnRelatorio.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new JanelaRelatorio().setVisible(true);
            }
        });

        btnIdioma = new JButton("Configurar Idioma");
        btnIdioma.setBounds(220, 120, 150, 40);
        add(btnIdioma);
        btnIdioma.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                LanguageManager.toggleLanguage();
            }
        });
        
        LanguageManager.registerWindow(this);
        updateLanguage();
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                LanguageManager.unregisterWindow(JanelaMenu.this);
            }
        });
    }

    @Override
    public void updateLanguage() {
        if (LanguageManager.isPortugues()) {
            setTitle("FitManager - Menu Principal");
            menuCadastros.setText("Cadastros");
            menuRelatorios.setText("Relatórios");
            menuConfig.setText("Configurações");
            itemUsuarios.setText("Usuários");
            itemAlunos.setText("Alunos");
            itemMatriculas.setText("Matrículas");
            itemRelatorio.setText("Relatório de Matrículas");
            itemIdioma.setText("Configurar Idioma");
            btnUsuarios.setText("Usuários");
            btnAlunos.setText("Alunos");
            btnMatriculas.setText("Matrículas");
            btnRelatorio.setText("Relatórios");
            btnIdioma.setText("Configurar Idioma");
        } else {
            setTitle("FitManager - Main Menu");
            menuCadastros.setText("Registrations");
            menuRelatorios.setText("Reports");
            menuConfig.setText("Settings");
            itemUsuarios.setText("Users");
            itemAlunos.setText("Students");
            itemMatriculas.setText("Enrollments");
            itemRelatorio.setText("Enrollment Report");
            itemIdioma.setText("Configure Language");
            btnUsuarios.setText("Users");
            btnAlunos.setText("Students");
            btnMatriculas.setText("Enrollments");
            btnRelatorio.setText("Reports");
            btnIdioma.setText("Configure Language");
        }
    }
}
