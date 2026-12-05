
package com.dashboard.controller;

import com.dashboard.dao.UsuarioDAO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/CambiarEstadoUsuarioServlet")
public class CambiarEstadoUsuarioServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sesion = request.getSession(false);

        // Verificar sesión
        if (sesion == null
                || sesion.getAttribute("usuario") == null) {

            response.sendRedirect(
                    request.getContextPath() + "/login.jsp");
            return;
        }

        // Verificar rol de administrador
        String rol = (String) sesion.getAttribute("rol");

        if (!"ADMINISTRADOR".equals(rol)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        try {
            int idUsuario = Integer.parseInt(
                    request.getParameter("idUsuario"));

            boolean activo = Boolean.parseBoolean(
                    request.getParameter("activo"));

            // Evitar que el administrador desactive su propia cuenta
            int idSesion = (Integer) sesion.getAttribute("idUsuario");

            if (idUsuario == idSesion) {
                response.sendRedirect(
                        request.getContextPath()
                        + "/UsuarioListadoServlet?error=propia");
                return;
            }

            UsuarioDAO usuarioDAO = new UsuarioDAO();

            boolean actualizado = usuarioDAO.cambiarEstado(
                    idUsuario, activo);

            if (actualizado) {
                response.sendRedirect(
                        request.getContextPath()
                        + "/UsuarioListadoServlet?estado=actualizado");
            } else {
                response.sendRedirect(
                        request.getContextPath()
                        + "/UsuarioListadoServlet?error=actualizar");
            }

        } catch (NumberFormatException | NullPointerException e) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/UsuarioListadoServlet?error=datos");
        }
    }
}
