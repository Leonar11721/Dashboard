package com.dashboard.service.importacion;

import com.dashboard.dao.Conexion;
import com.dashboard.dao.PeriodoDAO;
import com.dashboard.dao.HistorialImportacionDAO;
import com.dashboard.dao.ResultadoDAO;
import com.dashboard.dao.ResumenDesempenoDAO;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.text.Normalizer;
import java.util.Locale;

public class ImportacionResultadosService {

    private final PeriodoDAO periodoDAO;
    private final HistorialImportacionDAO historialDAO;
    private final ResultadoDAO resultadoDAO;
    private final ResumenDesempenoDAO resumenDAO;
    private final ValidacionColaboradoresService validador;

    public ImportacionResultadosService() {

        this.periodoDAO = new PeriodoDAO();
        this.historialDAO = new HistorialImportacionDAO();
        this.resultadoDAO = new ResultadoDAO();
        this.resumenDAO = new ResumenDesempenoDAO();
        this.validador = new ValidacionColaboradoresService();
    }

    // Ejecutar la importación completa
    public List<String> importar(
            List<RegistroExcel> registros,
            String nombreArchivo) throws SQLException {

        // 1. Validar colaboradores
        List<String> errores = validador.validar(registros);

        if (!errores.isEmpty()) {

            registrarHistorial(
                    nombreArchivo,
                    null,
                    registros == null ? 0 : registros.size(),
                    0,
                    registros == null ? 0 : registros.size(),
                    "RECHAZADA"
            );

            return errores;
        }

        // 2. Obtener IDs de colaboradores
        Map<String, Integer> ids = validador.obtenerIds(registros);

        // 3. Obtener o crear periodo del día
        LocalDate hoy = LocalDate.now(
                ZoneId.of("America/Mexico_City")
        );

        Date fecha = Date.valueOf(hoy);

        int idPeriodo;

        try (Connection conexion = Conexion.conectar()) {

            if (conexion == null) {
                throw new SQLException(
                        "No fue posible conectar con MySQL."
                );
            }

            idPeriodo = periodoDAO.obtenerOCrearPeriodo(
                    conexion,
                    fecha
            );
        }

        // 4. Registrar el intento de importación
        int idImportacion = registrarHistorial(
                nombreArchivo,
                idPeriodo,
                registros.size(),
                0,
                0,
                "EN_PROCESO"
        );

        Connection conexion = null;
        boolean transaccionIniciada = false;

        try {

            conexion = Conexion.conectar();

            if (conexion == null) {
                throw new SQLException(
                        "No fue posible conectar con MySQL."
                );
            }

            conexion.setAutoCommit(false);
            transaccionIniciada = true;

            // 5. Eliminar resultados anteriores del periodo
            String sqlResultados =
                    "DELETE FROM resultados WHERE id_periodo = ?";

            try (PreparedStatement ps =
                    conexion.prepareStatement(sqlResultados)) {

                ps.setInt(1, idPeriodo);
                ps.executeUpdate();
            }

            // 6. Eliminar resúmenes anteriores del periodo
            String sqlResumen =
                    "DELETE FROM resumen_desempeno WHERE id_periodo = ?";

            try (PreparedStatement ps =
                    conexion.prepareStatement(sqlResumen)) {

                ps.setInt(1, idPeriodo);
                ps.executeUpdate();
            }

            // 7. Guardar los nuevos resultados
            for (RegistroExcel registro : registros) {

                String clave = normalizar(
                        registro.getNombre()
                );

                Integer idColaborador = ids.get(clave);

                if (idColaborador == null) {
                    throw new SQLException(
                            "No se encontró el ID del colaborador: "
                            + registro.getNombre()
                    );
                }

                // Cash de 1 a 7 días
                guardarMetrica(
                        conexion,
                        idColaborador,
                        idPeriodo,
                        1,
                        registro.getPoints1a7(),
                        registro.getCash1a7()
                );

                // Cash de 8 a 30 días
                guardarMetrica(
                        conexion,
                        idColaborador,
                        idPeriodo,
                        2,
                        registro.getPoints8a30(),
                        registro.getCash8a30()
                );

                // Cash de 31 a 90 días
                guardarMetrica(
                        conexion,
                        idColaborador,
                        idPeriodo,
                        3,
                        registro.getPoints31a90(),
                        registro.getCash31a90()
                );

                // PTP
                guardarMetrica(
                        conexion,
                        idColaborador,
                        idPeriodo,
                        4,
                        registro.getPtp(),
                        null
                );

                // PTP%
                guardarMetrica(
                        conexion,
                        idColaborador,
                        idPeriodo,
                        5,
                        registro.getPtpPorcentaje(),
                        null
                );

                // KPTP%
                guardarMetrica(
                        conexion,
                        idColaborador,
                        idPeriodo,
                        6,
                        registro.getKptp(),
                        null
                );

                // Guardar promedio y bucket
                boolean resumenGuardado = resumenDAO.guardar(
                        conexion,
                        idColaborador,
                        idPeriodo,
                        registro.getPoints(),
                        registro.getBucket()
                );

                if (!resumenGuardado) {
                    throw new SQLException(
                            "No se pudo guardar el resumen de: "
                            + registro.getNombre()
                    );
                }
            }

            // 8. Actualizar historial dentro de la transacción
            boolean historialActualizado =
                    historialDAO.actualizarEstado(
                            conexion,
                            idImportacion,
                            registros.size(),
                            registros.size(),
                            0,
                            "EXITOSA"
                    );

            if (!historialActualizado) {
                throw new SQLException(
                        "No se pudo confirmar el historial."
                );
            }

            // 9. Confirmar resultados e historial juntos
            conexion.commit();

            return errores;

        } catch (Exception e) {

            // Revertir todos los cambios de la transacción
            if (conexion != null && transaccionIniciada) {
                try {
                    conexion.rollback();
                } catch (SQLException ex) {
                    e.addSuppressed(ex);
                }
            }

            // Registrar el rechazo en una conexión independiente
            try {
                actualizarHistorial(
                        idImportacion,
                        registros.size(),
                        0,
                        registros.size(),
                        "RECHAZADA"
                );
            } catch (SQLException ex) {
                e.addSuppressed(ex);
            }

            if (e instanceof SQLException) {
                throw (SQLException) e;
            }

            throw new SQLException(
                    "Error durante la importación.",
                    e
            );

        } finally {

            if (conexion != null) {
                try {
                    conexion.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    // Guardar una métrica individual
    private void guardarMetrica(
            Connection conexion,
            int idColaborador,
            int idPeriodo,
            int idMetrica,
            BigDecimal puntuacion,
            BigDecimal valorObtenido) throws SQLException {

        if (puntuacion == null) {
            throw new SQLException(
                    "Se encontró una puntuación vacía."
            );
        }

        resultadoDAO.guardar(
                conexion,
                idColaborador,
                idPeriodo,
                idMetrica,
                puntuacion,
                valorObtenido
        );
    }

    // Registrar un intento de importación
    private int registrarHistorial(
            String nombreArchivo,
            Integer idPeriodo,
            int procesados,
            int correctos,
            int errores,
            String estado) throws SQLException {

        try (Connection conexion = Conexion.conectar()) {

            if (conexion == null) {
                throw new SQLException(
                        "No fue posible registrar el historial."
                );
            }

            return historialDAO.registrar(
                    conexion,
                    nombreArchivo,
                    idPeriodo,
                    procesados,
                    correctos,
                    errores,
                    estado
            );
        }
    }

    // Actualizar historial mediante conexión independiente
    private void actualizarHistorial(
            int idImportacion,
            int procesados,
            int correctos,
            int errores,
            String estado) throws SQLException {

        try (Connection conexion = Conexion.conectar()) {

            if (conexion == null) {
                throw new SQLException(
                        "No fue posible actualizar el historial."
                );
            }

            boolean actualizado = historialDAO.actualizarEstado(
                    conexion,
                    idImportacion,
                    procesados,
                    correctos,
                    errores,
                    estado
            );

            if (!actualizado) {
                throw new SQLException(
                        "No se pudo actualizar el historial."
                );
            }
        }
    }

    // Normalizar nombres
    private String normalizar(String nombre) {

        String normalizado = Normalizer.normalize(
                nombre.trim().replaceAll("\\s+", " "),
                Normalizer.Form.NFD
        );

        return normalizado
                .replaceAll("\\p{M}", "")
                .toLowerCase(Locale.ROOT);
    }
}
