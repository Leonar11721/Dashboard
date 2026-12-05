package com.dashboard.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

public class HistorialImportacionDAO {

    // Registrar un intento de importación
    public int registrar(
            Connection conexion,
            String nombreArchivo,
            Integer idPeriodo,
            int procesados,
            int correctos,
            int errores,
            String estado) throws SQLException {

        String sql = "INSERT INTO historial_importaciones "
                + "(nombre_archivo, id_periodo, registros_procesados, "
                + "registros_correctos, registros_error, estado) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = conexion.prepareStatement(
                sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, nombreArchivo);

            if (idPeriodo != null) {
                ps.setInt(2, idPeriodo);
            } else {
                ps.setNull(2, Types.INTEGER);
            }

            ps.setInt(3, procesados);
            ps.setInt(4, correctos);
            ps.setInt(5, errores);
            ps.setString(6, estado);

            int filas = ps.executeUpdate();

            if (filas == 0) {
                throw new SQLException(
                        "No fue posible registrar la importación."
                );
            }

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }

        throw new SQLException(
                "No se pudo recuperar el ID de la importación."
        );
    }

    // Actualizar el resultado de una importación
    public boolean actualizarEstado(
            Connection conexion,
            int idImportacion,
            int procesados,
            int correctos,
            int errores,
            String estado) throws SQLException {

        String sql = "UPDATE historial_importaciones SET "
                + "registros_procesados = ?, "
                + "registros_correctos = ?, "
                + "registros_error = ?, "
                + "estado = ? "
                + "WHERE id_importacion = ?";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, procesados);
            ps.setInt(2, correctos);
            ps.setInt(3, errores);
            ps.setString(4, estado);
            ps.setInt(5, idImportacion);

            int filas = ps.executeUpdate();

            if (filas == 0) {

                // Comprobar si el historial existe
                String consulta = "SELECT id_importacion "
                        + "FROM historial_importaciones "
                        + "WHERE id_importacion = ?";

                try (PreparedStatement consultaPS =
                        conexion.prepareStatement(consulta)) {

                    consultaPS.setInt(1, idImportacion);

                    try (ResultSet rs = consultaPS.executeQuery()) {

                        if (!rs.next()) {
                            throw new SQLException(
                                    "No existe el registro de historial."
                            );
                        }
                    }
                }
            }

            return true;
        }
    }
}
