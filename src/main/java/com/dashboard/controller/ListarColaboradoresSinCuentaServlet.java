package com.dashboard.controller;

import com.dashboard.dao.ColaboradorDAO;
import com.dashboard.model.Colaborador;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/ListarColaboradoresSinCuentaServlet")
public class ListarColaboradoresSinCuentaServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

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

        ColaboradorDAO colaboradorDAO = new ColaboradorDAO();

        List<Colaborador> colaboradores =
                colaboradorDAO.listarSinCuenta();

        request.setAttribute("colaboradores", colaboradores);

        request.getRequestDispatcher(
                "/admin/asignarCuenta.jsp"
        ).forward(request, response);
    }
}
