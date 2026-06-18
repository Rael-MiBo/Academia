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

public class AlunoDAO {
    private Connection connection;

    public AlunoDAO() {
        this.connection = ConnectionFactory.getConnection();
    }

    public boolean inserir(Aluno a) {
        String sql = "INSERT INTO aluno (nome, cpf, telefone) VALUES (?, ?, ?)";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, a.getNome());
            stmt.setString(2, a.getCpf());
            stmt.setString(3, a.getTelefone());
            stmt.executeUpdate();
            stmt.close();
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao inserir aluno: " + e.getMessage());
            return false;
        }
    }

    public List<Aluno> pesquisarComplexa(String criterio, String valor) {
        List<Aluno> lista = new ArrayList<>();
        String sql;
        try {
            if (criterio.equals("ID")) {
                sql = "SELECT * FROM aluno WHERE idAluno = ?";
                PreparedStatement stmt = connection.prepareStatement(sql);
                stmt.setInt(1, Integer.parseInt(valor));
                ResultSet rs = stmt.executeQuery();
                while (rs.next()) {
                    Aluno a = new Aluno();
                    a.setIdAluno(rs.getInt("idAluno"));
                    a.setNome(rs.getString("nome"));
                    a.setCpf(rs.getString("cpf"));
                    a.setTelefone(rs.getString("telefone"));
                    lista.add(a);
                }
                stmt.close();
            } else if (criterio.equals("Nome")) {
                sql = "SELECT * FROM aluno WHERE nome LIKE ?";
                PreparedStatement stmt = connection.prepareStatement(sql);
                stmt.setString(1, "%" + valor + "%");
                ResultSet rs = stmt.executeQuery();
                while (rs.next()) {
                    Aluno a = new Aluno();
                    a.setIdAluno(rs.getInt("idAluno"));
                    a.setNome(rs.getString("nome"));
                    a.setCpf(rs.getString("cpf"));
                    a.setTelefone(rs.getString("telefone"));
                    lista.add(a);
                }
                stmt.close();
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao pesquisar aluno: " + e.getMessage());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Erro ao converter ID: " + e.getMessage());
        }
        return lista;
    }

    public List<List> listarTodos() {
        List<List> lista = new ArrayList<>();
        String sql = "SELECT * FROM aluno";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                List<Object> linha = new ArrayList<>();
                linha.add(rs.getInt("idAluno"));
                linha.add(rs.getString("nome"));
                linha.add(rs.getString("cpf"));
                linha.add(rs.getString("telefone"));
                lista.add(linha);
            }
            stmt.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao listar alunos: " + e.getMessage());
        }
        return lista;
    }

    public void atualizar(Aluno a) {
        String sql = "UPDATE aluno SET nome = ?, cpf = ?, telefone = ? WHERE idAluno = ?";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, a.getNome());
            stmt.setString(2, a.getCpf());
            stmt.setString(3, a.getTelefone());
            stmt.setInt(4, a.getIdAluno());
            stmt.executeUpdate();
            stmt.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao atualizar aluno: " + e.getMessage());
        }
    }

    public void excluir(int id) {
        String sql = "DELETE FROM aluno WHERE idAluno = ?";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.executeUpdate();
            stmt.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao excluir aluno: " + e.getMessage());
        }
    }
}
