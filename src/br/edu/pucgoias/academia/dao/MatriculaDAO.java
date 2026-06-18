package br.edu.pucgoias.academia.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import br.edu.pucgoias.academia.factory.ConnectionFactory;
import br.edu.pucgoias.academia.model.Aluno;
import br.edu.pucgoias.academia.model.Matricula;

public class MatriculaDAO {
    private Connection connection;

    public MatriculaDAO() {
        this.connection = ConnectionFactory.getConnection();
    }

    public boolean inserir(Matricula m) {
        String sql = "INSERT INTO matricula (dataInicio, plano, valor, idaluno) VALUES (?, ?, ?, ?)";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, m.getDataInicio());
            stmt.setString(2, m.getPlano());
            stmt.setDouble(3, m.getValor());
            stmt.setInt(4, m.getAluno().getIdAluno());
            stmt.executeUpdate();
            stmt.close();
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao inserir matrícula: " + e.getMessage());
            return false;
        }
    }

    public List<Matricula> listarOrdenado(String campo) {
        List<Matricula> lista = new ArrayList<>();
        String sql = "SELECT m.*, a.nome, a.cpf, a.telefone FROM matricula m INNER JOIN aluno a ON m.idaluno = a.idAluno ORDER BY " + campo;
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Aluno aluno = new Aluno();
                aluno.setIdAluno(rs.getInt("idaluno"));
                aluno.setNome(rs.getString("nome"));
                aluno.setCpf(rs.getString("cpf"));
                aluno.setTelefone(rs.getString("telefone"));

                Matricula m = new Matricula();
                m.setIdMatricula(rs.getInt("idMatricula"));
                m.setDataInicio(rs.getString("dataInicio"));
                m.setPlano(rs.getString("plano"));
                m.setValor(rs.getDouble("valor"));
                m.setAluno(aluno);
                lista.add(m);
            }
            stmt.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao listar matrículas: " + e.getMessage());
        }
        return lista;
    }

    public void atualizar(Matricula m) {
        String sql = "UPDATE matricula SET dataInicio = ?, plano = ?, valor = ?, idaluno = ? WHERE idMatricula = ?";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, m.getDataInicio());
            stmt.setString(2, m.getPlano());
            stmt.setDouble(3, m.getValor());
            stmt.setInt(4, m.getAluno().getIdAluno());
            stmt.setInt(5, m.getIdMatricula());
            stmt.executeUpdate();
            stmt.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao atualizar matrícula: " + e.getMessage());
        }
    }

    public void excluir(int id) {
        String sql = "DELETE FROM matricula WHERE idMatricula = ?";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.executeUpdate();
            stmt.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao excluir matrícula: " + e.getMessage());
        }
    }
}
