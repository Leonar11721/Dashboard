package com.dashboard.dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ResultadoDAO {

    public void guardar(Connection conexion,
                        int idColaborador,
                        int idPeriodo,
                        int idMetrica,
                        BigDecimal puntuacion,
                        BigDecimal valorObtenido) throws SQLException {

        String sql = "INSERT INTO resultados "
                + "(id_colaborador, id_periodo, id_metrica, puntuacion, valor_obtenido) "
                + "VALUES (?, ?, ?, ?, ?) "
                + "ON DUPLICATE KEY UPDATE "
                + "puntuacion = VALUES(puntuacion), "
                + "valor_obtenido = VALUES(valor_obtenido)";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idColaborador);
            ps.setInt(2, idPeriodo);
            ps.setInt(3, idMetrica);
            ps.setBigDecimal(4, puntuacion);

            if (valorObtenido != null) {
                ps.setBigDecimal(5, valorObtenido);
            } else {
                ps.setNull(5, java.sql.Types.DECIMAL);
            }

            ps.executeUpdate();
        }
    }

    public boolean eliminarPorPeriodo(Connection conexion, int idPeriodo)
            throws SQLException {

        String sql = "DELETE FROM resultados WHERE id_periodo = ?";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idPeriodo);

            return ps.executeUpdate() >= 0;
        }
    }
}