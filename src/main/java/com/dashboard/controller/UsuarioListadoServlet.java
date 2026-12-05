package com.dashboard.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.dashboard.dao.Conexion;

@WebServlet("/UsuarioListadoServlet")
public class UsuarioListadoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession sesion = request.getSession(false);

        // Verificar que exista una sesión
        if (sesion == null
                || sesion.getAttribute("usuario") == null) {

            response.sendRedirect(
                    request.getContextPath() + "/login.jsp"
            );
            return;
        }

        // Verificar que sea administrador
        String rol = (String) sesion.getAttribute("rol");

        if (!"ADMINISTRADOR".equals(rol)) {
            response.sendError(403, "Acceso denegado.");
            return;
        }

        List<Map<String, Object>> usuarios = new ArrayList<>();

        String sql = "SELECT "
                + "u.id_usuario, "
                + "u.nombre, "
                + "u.correo, "
                + "u.rol, "
                + "u.activo, "
                + "c.id_colaborador, "
                + "c.numero_empleado, "
                + "c.equipo "
                + "FROM usuarios u "
                + "LEFT JOIN colaboradores c "
                + "ON u.id_usuario = c.id_usuario "
                + "ORDER BY u.id_usuario";

        try (Connection conexion = Conexion.conectar()) {

            if (conexion == null) {
                throw new SQLException("No se pudo conectar con MySQL.");
            }

            try (PreparedStatement ps =
                    conexion.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Map<String, Object> fila = new HashMap<>();

                    fila.put("idUsuario",
                            rs.getInt("id_usuario"));

                    fila.put("nombre",
                            rs.getString("nombre"));

                    fila.put("correo",
                            rs.getString("correo"));

                    fila.put("rol",
                            rs.getString("rol"));

                    fila.put("activo",
                            rs.getBoolean("activo"));

                    fila.put("idColaborador",
                            rs.getObject("id_colaborador"));

                    fila.put("numeroEmpleado",
                            rs.getString("numero_empleado"));

                    fila.put("equipo",
                            rs.getString("equipo"));

                    usuarios.add(fila);
                }
            }

            request.setAttribute("usuarios", usuarios);

            request.getRequestDispatcher(
                    "/admin/listadoUsuarios.jsp"
            ).forward(request, response);

        } catch (SQLException e) {

            e.printStackTrace();

            response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "No fue posible consultar los usuarios."
            );
        }
    }
}
