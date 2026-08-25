package com.github.dougbrunos.dao;

import com.github.dougbrunos.config.DatabaseConfig;
import com.github.dougbrunos.model.Cidade;

import java.sql.*;

public class CidadeDAOImpl implements CidadeDAO {

    @Override
    public long salvar(Cidade cidade) {
        String sql = "INSERT INTO cidades (nome) VALUES (?)";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, cidade.getNome());
            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    long id = rs.getLong(1);
                    System.out.println("Cidade registrada com sucesso! ID: " + id);
                    return id;
                } else {
                    throw new SQLException("Falha ao obter o ID gerado.");
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar cidade no banco de dados ", e);
        }
    }

    @Override
    public Cidade buscarPorId(long id) {
        String sql = "SELECT * FROM cidades WHERE id = ? LIMIT 1";

        try (Connection conn = DatabaseConfig.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Cidade(
                            rs.getInt("id"),
                            rs.getString("nome")
                    );
                } else {
                    System.out.println("Não existe registros");
                    return null;
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar cidade ", e);
        }
    }

    @Override
    public Cidade buscarPorNome(String nome) {
        String sql = "SELECT * FROM cidades WHERE nome = ? LIMIT 1";

        try (Connection conn = DatabaseConfig.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nome);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Cidade(
                            rs.getInt("id"),
                            rs.getString("nome")
                    );
                } else {
                    System.out.println("Não existe registros");
                    return null;
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar cidade ", e);
        }
    }

}