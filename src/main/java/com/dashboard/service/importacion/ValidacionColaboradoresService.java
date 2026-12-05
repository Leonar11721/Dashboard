package com.dashboard.service.importacion;

import com.dashboard.dao.Conexion;
import com.dashboard.model.Colaborador;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

public class ValidacionColaboradoresService {

    // Validar todos los colaboradores del Excel
    public List<String> validar(List<RegistroExcel> registros)
            throws SQLException {

        List<String> errores = new ArrayList<>();

        if (registros == null || registros.isEmpty()) {
            errores.add("El Excel no contiene colaboradores.");
            return errores;
        }

        Map<String, List<Colaborador>> colaboradoresBD =
                obtenerColaboradores();

        Set<String> nombresExcel = new HashSet<>();

        for (RegistroExcel registro : registros) {

            if (registro.getNombre() == null
                    || registro.getNombre().trim().isEmpty()) {

                errores.add("Se encontró un colaborador sin nombre.");
                continue;
            }

            String nombre = registro.getNombre().trim();
            String clave = normalizar(nombre);

            if (!nombresExcel.add(clave)) {
                errores.add(
                        "El colaborador aparece más de una vez en el Excel: "
                        + nombre
                );
                continue;
            }

            List<Colaborador> coincidencias =
                    colaboradoresBD.get(clave);

            if (coincidencias == null || coincidencias.isEmpty()) {
                errores.add(
                        "El colaborador no existe en la base de datos: "
                        + nombre
                );
                continue;
            }

            if (coincidencias.size() > 1) {
                errores.add(
                        "El nombre corresponde a varios perfiles: "
                        + nombre
                );
                continue;
            }

            Colaborador colaborador = coincidencias.get(0);

            if (!colaborador.isActivo()) {
                errores.add(
                        "El colaborador está inactivo: "
                        + nombre
                );
            }
        }

        return errores;
    }

    // Obtener IDs de colaboradores después de validar
    public Map<String, Integer> obtenerIds(
            List<RegistroExcel> registros) throws SQLException {

        Map<String, List<Colaborador>> colaboradoresBD =
                obtenerColaboradores();

        Map<String, Integer> ids = new HashMap<>();

        for (RegistroExcel registro : registros) {

            String nombre = registro.getNombre();

            if (nombre == null || nombre.trim().isEmpty()) {
                throw new SQLException(
                        "Se encontró un colaborador sin nombre."
                );
            }

            String clave = normalizar(nombre);

            List<Colaborador> coincidencias =
                    colaboradoresBD.get(clave);

            if (coincidencias == null || coincidencias.size() != 1) {
                throw new SQLException(
                        "No se pudo identificar de forma única al colaborador: "
                        + nombre
                );
            }

            Colaborador colaborador = coincidencias.get(0);

            if (!colaborador.isActivo()) {
                throw new SQLException(
                        "El colaborador está inactivo: " + nombre
                );
            }

            ids.put(clave, colaborador.getIdColaborador());
        }

        return ids;
    }

    // Consultar colaboradores registrados
    private Map<String, List<Colaborador>> obtenerColaboradores()
            throws SQLException {

        Map<String, List<Colaborador>> mapa = new HashMap<>();

        String sql =
                "SELECT id_colaborador, nombre, apellido, activo "
                + "FROM colaboradores";

        try (Connection conexion = Conexion.conectar()) {

            if (conexion == null) {
                throw new SQLException(
                        "No fue posible conectar con la base de datos."
                );
            }

            try (PreparedStatement ps =
                    conexion.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Colaborador colaborador = new Colaborador();

                    colaborador.setIdColaborador(
                            rs.getInt("id_colaborador")
                    );

                    colaborador.setNombre(
                            rs.getString("nombre")
                    );

                    colaborador.setApellido(
                            rs.getString("apellido")
                    );

                    colaborador.setActivo(
                            rs.getBoolean("activo")
                    );

                    String nombreCompleto =
                            colaborador.getNombre() + " "
                            + colaborador.getApellido();

                    String clave = normalizar(nombreCompleto);

                    mapa.computeIfAbsent(
                            clave,
                            k -> new ArrayList<Colaborador>()
                    ).add(colaborador);
                }
            }
        }

        return mapa;
    }

    // Normalizar nombres para compararlos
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
