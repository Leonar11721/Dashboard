package com.dashboard.dao;

import com.dashboard.model.ResumenBucket;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

public class RankingDAO {

    public List<ResumenBucket> obtenerResumenBuckets(
            Connection conexion,
            int idPeriodo) throws SQLException {

        List<ResumenBucket> lista = new ArrayList<>();

        String sql =
                "SELECT bucket, " +
                "COUNT(*) AS cantidad_colaboradores, " +
                "AVG(promedio) AS promedio_bucket " +
                "FROM resumen_desempeno " +
                "WHERE id_periodo = ? " +
                "GROUP BY bucket " +
                "ORDER BY bucket ASC";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idPeriodo);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    ResumenBucket resumen = new ResumenBucket();

                    resumen.setBucket(rs.getInt("bucket"));

                    resumen.setCantidadColaboradores(
                            rs.getInt("cantidad_colaboradores")
                    );

                    resumen.setPromedio(
                            rs.getBigDecimal("promedio_bucket")
                    );

                    lista.add(resumen);
                }
            }
        }

        return lista;
    }
}
