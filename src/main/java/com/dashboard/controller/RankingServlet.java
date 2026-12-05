package com.dashboard.controller;

import com.dashboard.dao.Conexion;
import com.dashboard.dao.DashboardDAO;
import com.dashboard.dao.RankingDAO;
import com.dashboard.model.DesempenoColaborador;
import com.dashboard.model.ResumenBucket;
import com.dashboard.model.Usuario;

import java.io.IOException;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "RankingServlet", urlPatterns = {"/RankingServlet"})
public class RankingServlet extends HttpServlet {

    private final DashboardDAO dashboardDAO = new DashboardDAO();
    private final RankingDAO rankingDAO = new RankingDAO();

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

        Usuario usuario =
                (Usuario) sesion.getAttribute("usuario");

        String rol = usuario.getRol();

        if (!"ADMINISTRADOR".equals(rol)
                && !"SUPERVISOR".equals(rol)
                && !"COLABORADOR".equals(rol)) {

            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        List<DesempenoColaborador> desempenos =
                new ArrayList<>();

        List<DesempenoColaborador> rankingGeneral =
                new ArrayList<>();

        List<ResumenBucket> resumenBuckets =
                new ArrayList<>();

        try (Connection conexion = Conexion.conectar()) {

            if (conexion == null) {
                throw new ServletException(
                        "No fue posible conectar con la base de datos."
                );
            }

            Integer idPeriodo = null;

            String periodoParametro =
                    request.getParameter("periodo");

            if (periodoParametro != null
                    && !periodoParametro.trim().isEmpty()) {

                try {
                    idPeriodo = Integer.parseInt(
                            periodoParametro.trim()
                    );

                    if (idPeriodo <= 0) {
                        throw new NumberFormatException();
                    }

                } catch (NumberFormatException e) {
                    response.sendError(
                            HttpServletResponse.SC_BAD_REQUEST,
                            "El periodo seleccionado no es válido."
                    );
                    return;
                }

            } else {
                idPeriodo =
                        dashboardDAO.obtenerUltimoPeriodo(conexion);
            }

            if (idPeriodo != null) {

                if ("COLABORADOR".equals(rol)) {

                    Integer idColaborador =
                            dashboardDAO.buscarIdColaboradorPorUsuario(
                                    conexion,
                                    usuario.getIdUsuario()
                            );

                    if (idColaborador == null) {
                        response.sendError(
                                HttpServletResponse.SC_FORBIDDEN,
                                "La cuenta no tiene un colaborador activo asociado."
                        );
                        return;
                    }

                    // Datos personales del colaborador.
                    desempenos =
                            dashboardDAO.listarPorPeriodo(
                                    conexion,
                                    idPeriodo,
                                    null,
                                    idColaborador
                            );

                    // Ranking general del periodo.
                    rankingGeneral =
                            dashboardDAO.listarPorPeriodo(
                                    conexion,
                                    idPeriodo,
                                    null,
                                    null
                            );

                } else {

                    // Administrador y supervisor conservan su consulta.
                    desempenos =
                            dashboardDAO.listarPorPeriodo(
                                    conexion,
                                    idPeriodo,
                                    null,
                                    null
                            );

                    rankingGeneral = desempenos;

                    resumenBuckets =
                            rankingDAO.obtenerResumenBuckets(
                                    conexion,
                                    idPeriodo
                            );
                }
            }

            request.setAttribute("usuario", usuario);
            request.setAttribute("rol", rol);
            request.setAttribute("idPeriodo", idPeriodo);
            request.setAttribute("desempenos", desempenos);
            request.setAttribute("rankingGeneral", rankingGeneral);
            request.setAttribute("resumenBuckets", resumenBuckets);

            request.getRequestDispatcher(
                    "/ranking/ranking.jsp"
            ).forward(request, response);

        } catch (Exception e) {

            throw new ServletException(
                    "Error al consultar el ranking.",
                    e
            );
        }
    }
}
