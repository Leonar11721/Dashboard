package com.dashboard.filter;

import java.io.IOException;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebFilter("/admin/*")
public class AutorizacionFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig)
            throws ServletException {
    }

    @Override
    public void doFilter(
            javax.servlet.ServletRequest request,
            javax.servlet.ServletResponse response,
            FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        HttpSession sesion = req.getSession(false);

        if (sesion == null
                || sesion.getAttribute("usuario") == null) {

            res.sendRedirect(
                    req.getContextPath() + "/login.jsp"
            );

            return;
        }

        String rol = (String) sesion.getAttribute("rol");

        if (!"ADMINISTRADOR".equals(rol)) {

            res.sendError(
                    HttpServletResponse.SC_FORBIDDEN,
                    "No tienes permisos para acceder a esta sección."
            );

            return;
        }

        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
    }
}
