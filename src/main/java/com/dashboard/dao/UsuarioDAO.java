package com.dashboard.dao;

import com.dashboard.model.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import org.mindrot.jbcrypt.BCrypt;

public class UsuarioDAO {

    // Registrar usuario
    public boolean registrar(Usuario usuario) {

        String sql = "INSERT INTO usuarios "
                + "(nombre, correo, contrasena, rol) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection conexion = Conexion.conectar()) {

            if (conexion == null) {
                return false;
            }

            return registrar(conexion, usuario);

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Registrar usuario utilizando una conexión compartida
    public boolean registrar(Connection conexion, Usuario usuario)
            throws SQLException {

        String sql = "INSERT INTO usuarios "
                + "(nombre, correo, contrasena, rol) "
                + "VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = conexion.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            String hash = BCrypt.hashpw(
                    usuario.getContrasena(),
                    BCrypt.gensalt(12)
            );

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getCorreo());
            ps.setString(3, hash);
            ps.setString(4, usuario.getRol());

            int filas = ps.executeUpdate();

            if (filas > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        usuario.setIdUsuario(rs.getInt(1));
                        return true;
                    }
                }
            }
        }

        return false;
    }

    // Buscar usuario por correo
    public Usuario buscarPorCorreo(String correo) {

        String sql = "SELECT * FROM usuarios WHERE correo = ?";

        try (Connection conexion = Conexion.conectar()) {

            if (conexion == null) {
                return null;
            }

            try (PreparedStatement ps = conexion.prepareStatement(sql)) {

                ps.setString(1, correo);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {
                        return mapearUsuario(rs);
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Validar inicio de sesión
    public Usuario iniciarSesion(String correo, String contrasena) {

        Usuario usuario = buscarPorCorreo(correo);

        if (usuario == null || !usuario.isActivo()) {
            return null;
        }

        try {
            if (BCrypt.checkpw(
                    contrasena,
                    usuario.getContrasena())) {

                return usuario;
            }

        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Convertir resultado SQL a objeto Usuario
    private Usuario mapearUsuario(ResultSet rs)
            throws SQLException {

        Usuario usuario = new Usuario();

        usuario.setIdUsuario(rs.getInt("id_usuario"));
        usuario.setNombre(rs.getString("nombre"));
        usuario.setCorreo(rs.getString("correo"));
        usuario.setContrasena(rs.getString("contrasena"));
        usuario.setRol(rs.getString("rol"));

        Timestamp fecha = rs.getTimestamp("fecha_creacion");
        usuario.setFechaCreacion(fecha);

        usuario.setActivo(rs.getBoolean("activo"));

        return usuario;
    }

    // Activar o desactivar usuario
    public boolean cambiarEstado(int idUsuario, boolean activo) {

        String sql = "UPDATE usuarios SET activo = ? "
                + "WHERE id_usuario = ?";

        try (Connection conexion = Conexion.conectar()) {

            if (conexion == null) {
                return false;
            }

            try (PreparedStatement ps = conexion.prepareStatement(sql)) {

                ps.setBoolean(1, activo);
                ps.setInt(2, idUsuario);

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}
