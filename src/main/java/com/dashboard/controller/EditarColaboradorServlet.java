package com.dashboard.controller;

import com.dashboard.dao.ColaboradorDAO;
import com.dashboard.model.Colaborador;
import com.dashboard.service.AdministracionService;
import java.io.IOException;
import java.util.Map;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/EditarColaboradorServlet")
public class EditarColaboradorServlet extends HttpServlet {

    private final ColaboradorDAO colaboradorDAO = new ColaboradorDAO();

    private final AdministracionService administracionService =
            new AdministracionService();

    // Mostrar formulario de edición
    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sesion = request.getSession(false);

        if (sesion == null
                || !"ADMINISTRADOR".equals(sesion.getAttribute("rol"))) {

            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        try {

            int idColaborador = Integer.parseInt(
                    request.getParameter("id"));

            Map<String, Object> datos =
                    colaboradorDAO.buscarPorIdConCorreo(idColaborador);

            if (datos == null) {

                response.sendRedirect(
                        request.getContextPath()
                        + "/UsuarioListadoServlet?error=noencontrado");

                return;
            }

            Colaborador colaborador =
                    (Colaborador) datos.get("colaborador");

            String correo = (String) datos.get("correo");

            request.setAttribute("colaborador", colaborador);
            request.setAttribute("correo", correo);

            request.getRequestDispatcher(
                    "/admin/editarColaborador.jsp"
            ).forward(request, response);

        } catch (NumberFormatException e) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/UsuarioListadoServlet?error=datos");
        }
    }

    // Guardar cambios
    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sesion = request.getSession(false);

        if (sesion == null
                || !"ADMINISTRADOR".equals(sesion.getAttribute("rol"))) {

            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        request.setCharacterEncoding("UTF-8");

        try {

            int idColaborador = Integer.parseInt(
                    request.getParameter("idColaborador"));

            int idUsuario = Integer.parseInt(
                    request.getParameter("idUsuario"));

            String nombre = request.getParameter("nombre");
            String apellido = request.getParameter("apellido");
            String numeroEmpleado = request.getParameter("numeroEmpleado");
            String equipo = request.getParameter("equipo");
            String correo = request.getParameter("correo");

            if (nombre == null || nombre.trim().isEmpty()
                    || apellido == null || apellido.trim().isEmpty()
                    || numeroEmpleado == null || numeroEmpleado.trim().isEmpty()
                    || equipo == null || equipo.trim().isEmpty()
                    || correo == null || correo.trim().isEmpty()) {

                response.sendRedirect(
                        request.getContextPath()
                        + "/EditarColaboradorServlet?id="
                        + idColaborador + "&error=campos");

                return;
            }

            Colaborador colaborador = new Colaborador();

            colaborador.setIdColaborador(idColaborador);
            colaborador.setIdUsuario(idUsuario);
            colaborador.setNombre(nombre.trim());
            colaborador.setApellido(apellido.trim());
            colaborador.setNumeroEmpleado(numeroEmpleado.trim());
            colaborador.setEquipo(equipo.trim());

            boolean actualizado =
                    administracionService.actualizarColaborador(
                            colaborador, correo.trim());

            if (actualizado) {

                response.sendRedirect(
                        request.getContextPath()
                        + "/UsuarioListadoServlet?edicion=exitoso");

            } else {

                response.sendRedirect(
                        request.getContextPath()
                        + "/EditarColaboradorServlet?id="
                        + idColaborador + "&error=actualizar");
            }

        } catch (NumberFormatException e) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/UsuarioListadoServlet?error=datos");
        }
    }
}
