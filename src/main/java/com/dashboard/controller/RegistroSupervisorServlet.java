package com.dashboard.controller;

import com.dashboard.dao.UsuarioDAO;
import com.dashboard.model.Usuario;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/RegistroSupervisorServlet")
public class RegistroSupervisorServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sesion = request.getSession(false);

        if (sesion == null
                || !"ADMINISTRADOR".equals(sesion.getAttribute("rol"))) {
            response.sendRedirect(
                    request.getContextPath() + "/login.jsp");
            return;
        }

        String nombre = request.getParameter("nombre");
        String correo = request.getParameter("correo");
        String contrasena = request.getParameter("contrasena");

        if (nombre == null || correo == null || contrasena == null
                || nombre.trim().isEmpty()
                || correo.trim().isEmpty()
                || contrasena.trim().length() < 10) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/admin/registrarSupervisor.jsp?error=datos");
            return;
        }

        try {
            Usuario usuario = new Usuario();

            usuario.setNombre(nombre.trim());
            usuario.setCorreo(correo.trim());
            usuario.setContrasena(contrasena);
            usuario.setRol("SUPERVISOR");
            usuario.setActivo(true);

            UsuarioDAO usuarioDAO = new UsuarioDAO();
            usuarioDAO.registrar(usuario);

            response.sendRedirect(
                    request.getContextPath()
                    + "/admin/usuarios.jsp?supervisor=exitoso");

        } catch (Exception e) {
            e.printStackTrace();

            response.sendRedirect(
                    request.getContextPath()
                    + "/admin/registrarSupervisor.jsp?error=registro");
        }
    }
}
