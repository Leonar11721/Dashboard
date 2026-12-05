package com.dashboard.controller;

import com.dashboard.dao.Conexion;
import com.dashboard.dao.DashboardDAO;
import com.dashboard.model.Usuario;
import com.dashboard.model.DesempenoColaborador;

import java.io.IOException;
import java.sql.Connection;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/DashboardServlet")
public class DashboardServlet extends HttpServlet {

    private final DashboardDAO dashboardDAO = new DashboardDAO();

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sesion = request.getSession(false);

        if (sesion == null
                || sesion.getAttribute("usuario") == null) {

            response.sendRedirect(
                    request.getContextPath() + "/login.jsp"
            );
            return;
        }

        Usuario usuario = (Usuario) sesion.getAttribute("usuario");

        String rol = usuario.getRol();

        if (!"ADMINISTRADOR".equals(rol)
                && !"SUPERVISOR".equals(rol)
                && !"COLABORADOR".equals(rol)) {

            response.sendError(403, "Acceso denegado.");
            return;
        }

        try (Connection conexion = Conexion.conectar()) {

            if (conexion == null) {
                throw new Exception("No se pudo conectar con MySQL.");
            }

            // Obtener el periodo seleccionado o el más reciente
            String periodoParametro =
                    request.getParameter("periodo");

            Integer idPeriodo = null;

            if (periodoParametro != null
                    && !periodoParametro.trim().isEmpty()) {

                try {
                    idPeriodo = Integer.parseInt(periodoParametro);
                } catch (NumberFormatException e) {
                    response.sendError(400, "Periodo inválido.");
                    return;
                }

            } else {
                idPeriodo = dashboardDAO.obtenerUltimoPeriodo(conexion);
            }

            if (idPeriodo == null) {

                request.setAttribute(
                        "mensaje",
                        "Todavía no existen periodos con resultados."
                );

                request.setAttribute(
                        "desempenos",
                        java.util.Collections.emptyList()
                );

                request.getRequestDispatcher(
                        "/dashboard/desempeno.jsp"
                ).forward(request, response);

                return;
            }

            // Resolver el colaborador si el usuario tiene ese rol
            Integer idColaborador = null;

            if ("COLABORADOR".equals(rol)) {

                idColaborador =
                        dashboardDAO.buscarIdColaboradorPorUsuario(
                                conexion,
                                usuario.getIdUsuario()
                        );

                if (idColaborador == null) {
                    response.sendError(
                            403,
                            "La cuenta no tiene un perfil de colaborador activo."
                    );
                    return;
                }
            }

            // El filtro de equipo solo aplica a administrador y supervisor
            String equipo = null;

            if ("ADMINISTRADOR".equals(rol)
                    || "SUPERVISOR".equals(rol)) {

                equipo = request.getParameter("equipo");
            }

            List<DesempenoColaborador> desempenos =
                    dashboardDAO.listarPorPeriodo(
                            conexion,
                            idPeriodo,
                            equipo,
                            idColaborador
                    );

            request.setAttribute("usuario", usuario);
            request.setAttribute("rol", rol);
            request.setAttribute("idPeriodo", idPeriodo);
            request.setAttribute("equipoSeleccionado", equipo);
            request.setAttribute("desempenos", desempenos);

            request.getRequestDispatcher(
                    "/dashboard/desempeno.jsp"
            ).forward(request, response);

        } catch (Exception e) {

            e.printStackTrace();

            throw new ServletException(
                    "No fue posible cargar el Dashboard de desempeño.",
                    e
            );
        }
    }
}
