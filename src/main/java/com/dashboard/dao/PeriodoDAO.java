package com.dashboard.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PeriodoDAO {

    // Buscar un periodo por fecha
    public Integer buscarPorFecha(
            Connection conexion,
            Date fecha) throws SQLException {

        String sql = "SELECT id_periodo FROM periodos "
                + "WHERE fecha_inicio = ? AND fecha_fin = ? "
                + "FOR UPDATE";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setDate(1, fecha);
            ps.setDate(2, fecha);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt("id_periodo");
                }
            }
        }

        return null;
    }

    // Obtener el periodo del día o crearlo si no existe
    public int obtenerOCrearPeriodo(
            Connection conexion,
            Date fecha) throws SQLException {

        Integer idPeriodo = buscarPorFecha(conexion, fecha);

        if (idPeriodo != null) {
            return idPeriodo;
        }

        String sql = "INSERT INTO periodos "
                + "(nombre, fecha_inicio, fecha_fin, estado) "
                + "VALUES (?, ?, ?, 'ABIERTO')";

        try (PreparedStatement ps = conexion.prepareStatement(
                sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, "Periodo " + fecha.toString());
            ps.setDate(2, fecha);
            ps.setDate(3, fecha);

            int filas = ps.executeUpdate();

            if (filas == 0) {
                throw new SQLException(
                        "No fue posible crear el periodo."
                );
            }

            try (ResultSet rs = ps.getGeneratedKeys()) {

                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }

        throw new SQLException(
                "No se pudo recuperar el ID del periodo."
        );
    }
}
