package com.dashboard.service;

import com.dashboard.dao.ColaboradorDAO;
import com.dashboard.dao.Conexion;
import com.dashboard.dao.UsuarioDAO;
import com.dashboard.model.Colaborador;
import com.dashboard.model.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AdministracionService {

    private final UsuarioDAO usuarioDAO;
    private final ColaboradorDAO colaboradorDAO;

    public AdministracionService() {
        this.usuarioDAO = new UsuarioDAO();
        this.colaboradorDAO = new ColaboradorDAO();
    }

    // Registrar usuario y colaborador en una sola transacción
    public boolean registrarColaborador(
            Usuario usuario,
            Colaborador colaborador) {

        Connection conexion = null;

        try {
            conexion = Conexion.conectar();

            if (conexion == null) {
                return false;
            }

            conexion.setAutoCommit(false);

            boolean usuarioRegistrado =
                    usuarioDAO.registrar(conexion, usuario);

            if (!usuarioRegistrado) {
                conexion.rollback();
                return false;
            }

            colaborador.setIdUsuario(usuario.getIdUsuario());

            boolean colaboradorRegistrado =
                    colaboradorDAO.registrar(conexion, colaborador);

            if (!colaboradorRegistrado) {
                conexion.rollback();
                return false;
            }

            conexion.commit();
            return true;

        } catch (SQLException e) {
            if (conexion != null) {
                try {
                    conexion.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }

            e.printStackTrace();

        } finally {
            if (conexion != null) {
                try {
                    conexion.setAutoCommit(true);
                    conexion.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }

        return false;
    }

    // Registrar colaborador sin crear una cuenta de usuario
    public boolean registrarColaboradorSinCuenta(
            Colaborador colaborador) {

        Connection conexion = null;

        try {
            conexion = Conexion.conectar();

            if (conexion == null) {
                return false;
            }

            conexion.setAutoCommit(false);

            // Comprobar que el número de empleado no exista
            String sqlValidar =
                    "SELECT COUNT(*) FROM colaboradores "
                    + "WHERE numero_empleado = ?";

            try (PreparedStatement ps =
                    conexion.prepareStatement(sqlValidar)) {

                ps.setString(
                        1,
                        colaborador.getNumeroEmpleado().trim()
                );

                try (java.sql.ResultSet rs = ps.executeQuery()) {
                    if (rs.next() && rs.getInt(1) > 0) {
                        conexion.rollback();
                        return false;
                    }
                }
            }

            // El colaborador no tendrá cuenta de usuario
            colaborador.setIdUsuario(null);
            colaborador.setActivo(true);

            boolean registrado =
                    colaboradorDAO.registrar(conexion, colaborador);

            if (!registrado) {
                conexion.rollback();
                return false;
            }

            conexion.commit();
            return true;

        } catch (SQLException e) {
            if (conexion != null) {
                try {
                    conexion.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }

            e.printStackTrace();

        } finally {
            if (conexion != null) {
                try {
                    conexion.setAutoCommit(true);
                    conexion.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }

        return false;
    }

    // Actualizar información de un colaborador y su cuenta
    public boolean actualizarColaborador(
            Colaborador colaborador,
            String correo) {

        Connection conexion = null;

        try {
            conexion = Conexion.conectar();

            if (conexion == null) {
                return false;
            }

            conexion.setAutoCommit(false);

            String sql = "UPDATE usuarios SET nombre = ?, correo = ? "
                    + "WHERE id_usuario = ?";

            try (PreparedStatement ps =
                    conexion.prepareStatement(sql)) {

                ps.setString(
                        1,
                        colaborador.getNombre() + " "
                        + colaborador.getApellido()
                );

                ps.setString(2, correo);
                ps.setInt(3, colaborador.getIdUsuario());

                int filas = ps.executeUpdate();

                if (filas == 0) {
                    conexion.rollback();
                    return false;
                }
            }

            boolean colaboradorActualizado =
                    actualizarColaboradorConConexion(
                            conexion, colaborador);

            if (!colaboradorActualizado) {
                conexion.rollback();
                return false;
            }

            conexion.commit();
            return true;

        } catch (SQLException e) {
            if (conexion != null) {
                try {
                    conexion.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }

            e.printStackTrace();

        } finally {
            if (conexion != null) {
                try {
                    conexion.setAutoCommit(true);
                    conexion.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }

        return false;
    }

    // Actualizar colaborador utilizando conexión compartida
    private boolean actualizarColaboradorConConexion(
            Connection conexion,
            Colaborador colaborador) throws SQLException {

        String sql = "UPDATE colaboradores SET "
                + "numero_empleado = ?, "
                + "nombre = ?, "
                + "apellido = ?, "
                + "equipo = ? "
                + "WHERE id_colaborador = ?";

        try (PreparedStatement ps =
                conexion.prepareStatement(sql)) {

            ps.setString(1, colaborador.getNumeroEmpleado());
            ps.setString(2, colaborador.getNombre());
            ps.setString(3, colaborador.getApellido());
            ps.setString(4, colaborador.getEquipo());
            ps.setInt(5, colaborador.getIdColaborador());

            return ps.executeUpdate() > 0;
        }
    }
}
