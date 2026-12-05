
package com.dashboard.controller;

import com.dashboard.dao.Conexion;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/PruebaConexion")
public class PruebaConexion extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = response.getWriter()) {

            try (Connection conexion = Conexion.conectar()) {

                if (conexion != null) {

                    out.println("<h1>Conexion exitosa</h1>");
                    out.println("<p>Java esta conectado con MySQL.</p>");
                    out.println("<p>Base de datos: dashboard_desempeno</p>");

                } else {

                    out.println("<h1>Error de conexion</h1>");
                    out.println("<p>No fue posible conectar con MySQL.</p>");

                }

            } catch (Exception e) {

                out.println("<h1>Error al probar la conexion</h1>");
                out.println("<p>" + e.getMessage() + "</p>");

                e.printStackTrace();
            }
        }
    }
}
