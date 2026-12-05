package com.dashboard.dao;

import com.dashboard.model.Colaborador;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ColaboradorDAO {

    public boolean registrar(Colaborador colaborador) {

        try (Connection conexion = Conexion.conectar()) {

            if (conexion == null) {
                return false;
            }

            return registrar(conexion, colaborador);

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean registrar(Connection conexion,
            Colaborador colaborador) throws SQLException {

        String sql = "INSERT INTO colaboradores "
                + "(numero_empleado, nombre, apellido, equipo, id_usuario, activo) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = conexion.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, colaborador.getNumeroEmpleado());
            ps.setString(2, colaborador.getNombre());
            ps.setString(3, colaborador.getApellido());
            ps.setString(4, colaborador.getEquipo());

            if (colaborador.getIdUsuario() != null) {
                ps.setInt(5, colaborador.getIdUsuario());
            } else {
                ps.setNull(5, java.sql.Types.INTEGER);
            }

            ps.setBoolean(6, colaborador.isActivo());

            int filas = ps.executeUpdate();

            if (filas > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        colaborador.setIdColaborador(rs.getInt(1));
                        return true;
                    }
                }
            }
        }

        return false;
    }

    public List<Colaborador> listar() {

        List<Colaborador> lista = new ArrayList<>();

        String sql = "SELECT * FROM colaboradores ORDER BY nombre";

        try (Connection conexion = Conexion.conectar()) {

            if (conexion == null) {
                return lista;
            }

            try (PreparedStatement ps = conexion.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    lista.add(mapearColaborador(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    public Colaborador buscarPorNumeroEmpleado(String numeroEmpleado) {

        String sql = "SELECT * FROM colaboradores WHERE numero_empleado = ?";

        try (Connection conexion = Conexion.conectar()) {

            if (conexion == null) {
                return null;
            }

            try (PreparedStatement ps = conexion.prepareStatement(sql)) {

                ps.setString(1, numeroEmpleado);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return mapearColaborador(rs);
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public Colaborador buscarPorId(int idColaborador) {

        String sql = "SELECT * FROM colaboradores WHERE id_colaborador = ?";

        try (Connection conexion = Conexion.conectar()) {

            if (conexion == null) {
                return null;
            }

            try (PreparedStatement ps = conexion.prepareStatement(sql)) {

                ps.setInt(1, idColaborador);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return mapearColaborador(rs);
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public Map<String, Object> buscarPorIdConCorreo(int idColaborador) {

        String sql = "SELECT c.*, u.correo "
                + "FROM colaboradores c "
                + "INNER JOIN usuarios u "
                + "ON c.id_usuario = u.id_usuario "
                + "WHERE c.id_colaborador = ?";

        try (Connection conexion = Conexion.conectar()) {

            if (conexion == null) {
                return null;
            }

            try (PreparedStatement ps = conexion.prepareStatement(sql)) {

                ps.setInt(1, idColaborador);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        Map<String, Object> datos = new HashMap<>();

                        datos.put("colaborador", mapearColaborador(rs));
                        datos.put("correo", rs.getString("correo"));

                        return datos;
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public boolean actualizar(Colaborador colaborador) {

        String sql = "UPDATE colaboradores SET "
                + "numero_empleado = ?, "
                + "nombre = ?, "
                + "apellido = ?, "
                + "equipo = ? "
                + "WHERE id_colaborador = ?";

        try (Connection conexion = Conexion.conectar()) {

            if (conexion == null) {
                return false;
            }

            try (PreparedStatement ps = conexion.prepareStatement(sql)) {

                ps.setString(1, colaborador.getNumeroEmpleado());
                ps.setString(2, colaborador.getNombre());
                ps.setString(3, colaborador.getApellido());
                ps.setString(4, colaborador.getEquipo());
                ps.setInt(5, colaborador.getIdColaborador());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Listar colaboradores activos que todavía no tienen cuenta
    public List<Colaborador> listarSinCuenta() {

        List<Colaborador> lista = new ArrayList<>();

        String sql = "SELECT * FROM colaboradores "
                + "WHERE id_usuario IS NULL "
                + "AND activo = 1 "
                + "ORDER BY nombre, apellido";

        try (Connection conexion = Conexion.conectar()) {

            if (conexion == null) {
                return lista;
            }

            try (PreparedStatement ps = conexion.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    lista.add(mapearColaborador(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    private Colaborador mapearColaborador(ResultSet rs)
            throws SQLException {

        Colaborador colaborador = new Colaborador();

        colaborador.setIdColaborador(rs.getInt("id_colaborador"));
        colaborador.setNumeroEmpleado(rs.getString("numero_empleado"));
        colaborador.setNombre(rs.getString("nombre"));
        colaborador.setApellido(rs.getString("apellido"));
        colaborador.setEquipo(rs.getString("equipo"));

        int idUsuario = rs.getInt("id_usuario");

        if (rs.wasNull()) {
            colaborador.setIdUsuario(null);
        } else {
            colaborador.setIdUsuario(idUsuario);
        }

        colaborador.setActivo(rs.getBoolean("activo"));

        return colaborador;
    }
}
