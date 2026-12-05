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

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String correo = request.getParameter("correo");
        String contrasena = request.getParameter("contrasena");

        UsuarioDAO dao = new UsuarioDAO();

        Usuario usuario = dao.iniciarSesion(
                correo,
                contrasena
        );

        if (usuario != null) {

            HttpSession sesion = request.getSession();

            sesion.setAttribute("usuario", usuario);
            sesion.setAttribute("idUsuario", usuario.getIdUsuario());
            sesion.setAttribute("nombre", usuario.getNombre());
            sesion.setAttribute("rol", usuario.getRol());

            String contexto = request.getContextPath();

            if ("COLABORADOR".equals(usuario.getRol())) {

                // El colaborador entra directamente a su panel personal.
                response.sendRedirect(
                        contexto + "/RankingServlet"
                );

            } else if ("ADMINISTRADOR".equals(usuario.getRol())
                    || "SUPERVISOR".equals(usuario.getRol())) {

                // Administrador y supervisor conservan su página principal.
                response.sendRedirect(
                        contexto + "/dashboard/inicio.jsp"
                );

            } else {

                sesion.invalidate();

                response.sendRedirect(
                        contexto + "/login.jsp?error=1"
                );
            }

        } else {

            response.sendRedirect(
                    request.getContextPath()
                    + "/login.jsp?error=1"
            );
        }
    }
}
