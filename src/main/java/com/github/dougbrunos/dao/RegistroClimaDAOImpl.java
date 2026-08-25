package com.github.dougbrunos.dao;

import com.github.dougbrunos.config.DatabaseConfig;
import com.github.dougbrunos.model.RegistroClima;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RegistroClimaDAOImpl implements RegistroClimaDAO {

    @Override
    public void salvar(RegistroClima registro) {
        String sql = "INSERT INTO historico_clima (temperatura, umidade, descricao_clima, data_consulta, cidade_id) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDouble(1, registro.getTemperatura());
            stmt.setInt(2, registro.getUmidade());
            stmt.setString(3, registro.getDescricaoClima());
            stmt.setDate(4, Date.valueOf(registro.getDataConsulta()));
            stmt.setLong(5, registro.getCidadeId());

            stmt.executeUpdate();
            System.out.println("Clima registrado no banco de dados com sucesso!");
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar registro de clima no banco de dados ", e);
        }
    }

    @Override
    public List<RegistroClima> listarTodos() {
        String sql = "SELECT * FROM historico_clima ORDER BY data_consulta DESC";
        List<RegistroClima> historico = new ArrayList<>();

        try (Connection conn = DatabaseConfig.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                RegistroClima registro = new RegistroClima(
                        rs.getInt("id"),
                        rs.getDouble("temperatura"),
                        rs.getInt("umidade"),
                        rs.getString("descricao_clima"),
                        rs.getTimestamp("data_consulta").toLocalDateTime().toLocalDate(),
                        rs.getInt("cidade_id")
                );
                historico.add(registro);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar histórico: ", e);
        }

        return historico;
    }

}