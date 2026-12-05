package com.dashboard.controller;

import com.dashboard.model.Usuario;
import com.dashboard.model.Colaborador;
import com.dashboard.service.AdministracionService;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/RegistroColaboradorSinCuentaServlet")
public class RegistroColaboradorSinCuentaServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String ruta = request.getContextPath()
                + "/admin/registrarColaborador.jsp";

        HttpSession sesion = request.getSession(false);

        if (sesion == null
                || sesion.getAttribute("usuario") == null) {

            response.sendRedirect(
                    request.getContextPath() + "/login.jsp"
            );
            return;
        }

        Usuario usuarioSesion =
                (Usuario) sesion.getAttribute("usuario");

        if (!"ADMINISTRADOR".equals(usuarioSesion.getRol())) {
            response.sendError(403, "Acceso denegado.");
            return;
        }

        String nombre = request.getParameter("nombre");
        String apellido = request.getParameter("apellido");
        String numeroEmpleado = request.getParameter("numeroEmpleado");
        String equipo = request.getParameter("equipo");

        if (nombre == null || apellido == null
                || numeroEmpleado == null || equipo == null
                || nombre.trim().isEmpty()
                || apellido.trim().isEmpty()
                || numeroEmpleado.trim().isEmpty()
                || equipo.trim().isEmpty()) {

            response.sendRedirect(ruta + "?error=datos");
            return;
        }

        Colaborador colaborador = new Colaborador();

        colaborador.setNombre(nombre.trim());
        colaborador.setApellido(apellido.trim());
        colaborador.setNumeroEmpleado(numeroEmpleado.trim());
        colaborador.setEquipo(equipo.trim());
        colaborador.setActivo(true);
        colaborador.setIdUsuario(null);

        AdministracionService servicio =
                new AdministracionService();

        boolean resultado =
                servicio.registrarColaboradorSinCuenta(colaborador);

        if (resultado) {
            response.sendRedirect(ruta + "?registro=exitoso");
        } else {
            response.sendRedirect(ruta + "?error=registro");
        }
    }
}
