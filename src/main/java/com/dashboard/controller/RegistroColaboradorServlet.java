package com.dashboard.controller;

import com.dashboard.model.Colaborador;
import com.dashboard.model.Usuario;
import com.dashboard.service.AdministracionService;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/RegistroColaboradorServlet")
public class RegistroColaboradorServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession sesion = request.getSession(false);

        // Verificar sesión
        if (sesion == null
                || sesion.getAttribute("usuario") == null) {

            response.sendRedirect(
                    request.getContextPath() + "/login.jsp"
            );
            return;
        }

        // Verificar rol administrativo
        String rol = (String) sesion.getAttribute("rol");

        if (!"ADMINISTRADOR".equals(rol)) {
            response.sendError(403, "Acceso denegado.");
            return;
        }

        // Obtener datos del formulario
        String nombre = request.getParameter("nombre");
        String apellido = request.getParameter("apellido");
        String numeroEmpleado = request.getParameter("numeroEmpleado");
        String equipo = request.getParameter("equipo");
        String correo = request.getParameter("correo");
        String contrasena = request.getParameter("contrasena");

        // Validar campos
        if (nombre == null || apellido == null
                || numeroEmpleado == null || equipo == null
                || correo == null || contrasena == null
                || nombre.trim().isEmpty()
                || apellido.trim().isEmpty()
                || numeroEmpleado.trim().isEmpty()
                || equipo.trim().isEmpty()
                || correo.trim().isEmpty()
                || contrasena.length() < 10) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/admin/registrar.jsp?error=datos"
            );
            return;
        }

        // Crear objeto Usuario
        Usuario usuario = new Usuario();

        usuario.setNombre(nombre.trim() + " " + apellido.trim());
        usuario.setCorreo(correo.trim());
        usuario.setContrasena(contrasena);
        usuario.setRol("COLABORADOR");

        // Crear objeto Colaborador
        Colaborador colaborador = new Colaborador();

        colaborador.setNumeroEmpleado(numeroEmpleado.trim());
        colaborador.setNombre(nombre.trim());
        colaborador.setApellido(apellido.trim());
        colaborador.setEquipo(equipo.trim());
        colaborador.setActivo(true);

        // Registrar ambos mediante el servicio
        AdministracionService servicio =
                new AdministracionService();

        boolean resultado = servicio.registrarColaborador(
                usuario,
                colaborador
        );

        if (resultado) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/admin/usuarios.jsp?registro=exitoso"
            );

        } else {

            response.sendRedirect(
                    request.getContextPath()
                    + "/admin/registrar.jsp?error=registro"
            );
        }
    }
}
