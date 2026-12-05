package com.dashboard.dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ResumenDesempenoDAO {

    public boolean guardar(
            Connection conexion,
            int idColaborador,
            int idPeriodo,
            BigDecimal promedio,
            int bucket) throws SQLException {

        String sql = "INSERT INTO resumen_desempeno "
                + "(id_colaborador, id_periodo, promedio, bucket) "
                + "VALUES (?, ?, ?, ?) "
                + "ON DUPLICATE KEY UPDATE "
                + "promedio = VALUES(promedio), "
                + "bucket = VALUES(bucket)";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idColaborador);
            ps.setInt(2, idPeriodo);
            ps.setBigDecimal(3, promedio);
            ps.setInt(4, bucket);

            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminarPorPeriodo(
            Connection conexion,
            int idPeriodo) throws SQLException {

        String sql = "DELETE FROM resumen_desempeno WHERE id_periodo = ?";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idPeriodo);

            return ps.executeUpdate() >= 0;
        }
    }
}
