package com.dashboard.controller;

import com.dashboard.dao.Conexion;
import com.dashboard.dao.ColaboradorDAO;
import com.dashboard.dao.UsuarioDAO;
import com.dashboard.model.Colaborador;
import com.dashboard.model.Usuario;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/AsignarCuentaColaboradorServlet")
public class AsignarCuentaColaboradorServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession sesion = request.getSession(false);

        if (sesion == null
                || sesion.getAttribute("usuario") == null) {
            response.sendRedirect(
                    request.getContextPath() + "/login.jsp");
            return;
        }

        String rol = (String) sesion.getAttribute("rol");

        if (!"ADMINISTRADOR".equals(rol)) {
            response.sendError(403, "Acceso denegado.");
            return;
        }

        String idTexto = request.getParameter("idColaborador");
        String correo = request.getParameter("correo");
        String contrasena = request.getParameter("contrasena");

        if (idTexto == null || correo == null || contrasena == null
                || idTexto.trim().isEmpty()
                || correo.trim().isEmpty()
                || contrasena.length() < 10) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/ListarColaboradoresSinCuentaServlet?error=datos");
            return;
        }

        int idColaborador;

        try {
            idColaborador = Integer.parseInt(idTexto);
        } catch (NumberFormatException e) {
            response.sendRedirect(
                    request.getContextPath()
                    + "/ListarColaboradoresSinCuentaServlet?error=datos");
            return;
        }

        Connection conexion = null;

        try {
            conexion = Conexion.conectar();

            if (conexion == null) {
                throw new SQLException("No hay conexión con la base de datos.");
            }

            conexion.setAutoCommit(false);

            // Buscar y bloquear el colaborador
            String sqlColaborador =
                    "SELECT * FROM colaboradores "
                    + "WHERE id_colaborador = ? FOR UPDATE";

            Colaborador colaborador;

            try (PreparedStatement ps =
                    conexion.prepareStatement(sqlColaborador)) {

                ps.setInt(1, idColaborador);

                try (ResultSet rs = ps.executeQuery()) {

                    if (!rs.next()) {
                        throw new SQLException("Colaborador inexistente.");
                    }

                    int idUsuarioActual = rs.getInt("id_usuario");

                    if (!rs.wasNull()) {
                        throw new SQLException(
                                "El colaborador ya tiene una cuenta.");
                    }

                    if (!rs.getBoolean("activo")) {
                        throw new SQLException(
                                "El colaborador está inactivo.");
                    }

                    colaborador = new Colaborador();
                    colaborador.setIdColaborador(
                            rs.getInt("id_colaborador"));
                    colaborador.setIdUsuario(null);
                    colaborador.setActivo(true);
                }
            }

            // Crear cuenta de usuario
            Usuario usuario = new Usuario();

            usuario.setNombre(
                    correo.trim().isEmpty()
                    ? ""
                    : obtenerNombreColaborador(conexion, idColaborador)
            );
            usuario.setCorreo(correo.trim());
            usuario.setContrasena(contrasena);
            usuario.setRol("COLABORADOR");
            usuario.setActivo(true);

            UsuarioDAO usuarioDAO = new UsuarioDAO();

            if (!usuarioDAO.registrar(conexion, usuario)) {
                throw new SQLException("No fue posible crear el usuario.");
            }

            // Vincular el usuario al colaborador existente
            String sqlActualizar =
                    "UPDATE colaboradores "
                    + "SET id_usuario = ? "
                    + "WHERE id_colaborador = ? "
                    + "AND id_usuario IS NULL "
                    + "AND activo = 1";

            try (PreparedStatement ps =
                    conexion.prepareStatement(sqlActualizar)) {

                ps.setInt(1, usuario.getIdUsuario());
                ps.setInt(2, colaborador.getIdColaborador());

                if (ps.executeUpdate() != 1) {
                    throw new SQLException(
                            "No fue posible vincular la cuenta.");
                }
            }

            conexion.commit();

            response.sendRedirect(
                    request.getContextPath()
                    + "/admin/usuarios.jsp?cuenta=exitoso");
            return;

        } catch (Exception e) {

            if (conexion != null) {
                try {
                    conexion.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }

            e.printStackTrace();

            response.sendRedirect(
                    request.getContextPath()
                    + "/ListarColaboradoresSinCuentaServlet?error=registro");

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
    }

    private String obtenerNombreColaborador(
            Connection conexion, int idColaborador)
            throws SQLException {

        String sql = "SELECT nombre, apellido "
                + "FROM colaboradores WHERE id_colaborador = ?";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idColaborador);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getString("nombre") + " "
                            + rs.getString("apellido");
                }
            }
        }

        throw new SQLException("No se encontró el colaborador.");
    }
}
