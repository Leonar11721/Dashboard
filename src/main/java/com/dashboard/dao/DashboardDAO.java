package com.dashboard.dao;

import com.dashboard.model.DesempenoColaborador;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

public class DashboardDAO {

    // Obtener el periodo más reciente
    public Integer obtenerUltimoPeriodo(Connection conexion)
            throws SQLException {

        String sql = "SELECT id_periodo FROM periodos "
                + "ORDER BY fecha_inicio DESC, id_periodo DESC "
                + "LIMIT 1";

        try (PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt("id_periodo");
            }
        }

        return null;
    }

    // Obtener el colaborador asociado a una cuenta
    public Integer buscarIdColaboradorPorUsuario(
            Connection conexion,
            int idUsuario) throws SQLException {

        String sql = "SELECT id_colaborador FROM colaboradores "
                + "WHERE id_usuario = ? AND activo = 1";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt("id_colaborador");
                }
            }
        }

        return null;
    }

    // Consultar desempeño por periodo, equipo y colaborador
    public List<DesempenoColaborador> listarPorPeriodo(
            Connection conexion,
            int idPeriodo,
            String equipo,
            Integer idColaborador) throws SQLException {

        List<DesempenoColaborador> lista = new ArrayList<>();

        StringBuilder sql = new StringBuilder();

        sql.append("SELECT ");
        sql.append("c.id_colaborador, ");
        sql.append("CONCAT(c.nombre, ' ', c.apellido) AS nombre_completo, ");
        sql.append("c.equipo, ");

        sql.append("MAX(CASE WHEN r.id_metrica = 1 ");
        sql.append("THEN r.valor_obtenido END) AS cash1a7, ");

        sql.append("MAX(CASE WHEN r.id_metrica = 2 ");
        sql.append("THEN r.valor_obtenido END) AS cash8a30, ");

        sql.append("MAX(CASE WHEN r.id_metrica = 3 ");
        sql.append("THEN r.valor_obtenido END) AS cash31a90, ");

        sql.append("MAX(CASE WHEN r.id_metrica = 1 ");
        sql.append("THEN r.puntuacion END) AS points1a7, ");

        sql.append("MAX(CASE WHEN r.id_metrica = 2 ");
        sql.append("THEN r.puntuacion END) AS points8a30, ");

        sql.append("MAX(CASE WHEN r.id_metrica = 3 ");
        sql.append("THEN r.puntuacion END) AS points31a90, ");

        sql.append("MAX(CASE WHEN r.id_metrica = 4 ");
        sql.append("THEN r.puntuacion END) AS ptp, ");

        sql.append("MAX(CASE WHEN r.id_metrica = 5 ");
        sql.append("THEN r.puntuacion END) AS ptp_porcentaje, ");

        sql.append("MAX(CASE WHEN r.id_metrica = 6 ");
        sql.append("THEN r.puntuacion END) AS kptp, ");

        sql.append("rd.promedio, ");
        sql.append("rd.bucket ");

        sql.append("FROM colaboradores c ");

        sql.append("INNER JOIN resumen_desempeno rd ");
        sql.append("ON c.id_colaborador = rd.id_colaborador ");
        sql.append("AND rd.id_periodo = ? ");

        sql.append("LEFT JOIN resultados r ");
        sql.append("ON c.id_colaborador = r.id_colaborador ");
        sql.append("AND r.id_periodo = rd.id_periodo ");

        sql.append("WHERE 1 = 1 ");

        if (equipo != null && !equipo.trim().isEmpty()) {
            sql.append("AND c.equipo = ? ");
        }

        if (idColaborador != null) {
            sql.append("AND c.id_colaborador = ? ");
        }

        sql.append("GROUP BY ");
        sql.append("c.id_colaborador, ");
        sql.append("c.nombre, ");
        sql.append("c.apellido, ");
        sql.append("c.equipo, ");
        sql.append("rd.promedio, ");
        sql.append("rd.bucket ");

        sql.append("ORDER BY ");
        sql.append("rd.bucket ASC, ");
        sql.append("rd.promedio DESC, ");
        sql.append("c.apellido ASC, ");
        sql.append("c.nombre ASC");

        try (PreparedStatement ps =
                conexion.prepareStatement(sql.toString())) {

            int parametro = 1;

            ps.setInt(parametro++, idPeriodo);

            if (equipo != null && !equipo.trim().isEmpty()) {
                ps.setString(parametro++, equipo.trim());
            }

            if (idColaborador != null) {
                ps.setInt(parametro, idColaborador);
            }

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    DesempenoColaborador d =
                            new DesempenoColaborador();

                    d.setIdColaborador(
                            rs.getInt("id_colaborador")
                    );

                    d.setNombre(
                            rs.getString("nombre_completo")
                    );

                    d.setEquipo(
                            rs.getString("equipo")
                    );

                    d.setCash1a7(rs.getBigDecimal("cash1a7"));
                    d.setCash8a30(rs.getBigDecimal("cash8a30"));
                    d.setCash31a90(rs.getBigDecimal("cash31a90"));

                    d.setPoints1a7(rs.getBigDecimal("points1a7"));
                    d.setPoints8a30(rs.getBigDecimal("points8a30"));
                    d.setPoints31a90(rs.getBigDecimal("points31a90"));

                    d.setPtp(rs.getBigDecimal("ptp"));
                    d.setPtpPorcentaje(rs.getBigDecimal("ptp_porcentaje"));
                    d.setKptp(rs.getBigDecimal("kptp"));

                    d.setPromedio(rs.getBigDecimal("promedio"));
                    d.setBucket(rs.getInt("bucket"));

                    lista.add(d);
                }
            }
        }

        return lista;
    }
}
