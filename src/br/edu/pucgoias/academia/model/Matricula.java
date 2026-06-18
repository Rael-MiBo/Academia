package br.edu.pucgoias.academia.model;

public class Matricula {
    private int idMatricula;
    private String dataInicio;
    private String plano;
    private double valor;
    private Aluno aluno;

    public Matricula() {
    }

    public Matricula(int idMatricula, String dataInicio, String plano, double valor, Aluno aluno) {
        this.idMatricula = idMatricula;
        this.dataInicio = dataInicio;
        this.plano = plano;
        this.valor = valor;
        this.aluno = aluno;
    }

    public int getIdMatricula() {
        return idMatricula;
    }

    public void setIdMatricula(int idMatricula) {
        this.idMatricula = idMatricula;
    }

    public String getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(String dataInicio) {
        this.dataInicio = dataInicio;
    }

    public String getPlano() {
        return plano;
    }

    public void setPlano(String plano) {
        this.plano = plano;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }
}
