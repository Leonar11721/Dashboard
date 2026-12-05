package com.dashboard.controller;

import com.dashboard.service.importacion.ExcelReaderService;
import com.dashboard.service.importacion.RegistroExcel;
import com.dashboard.service.importacion.ImportacionResultadosService;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Locale;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;

@WebServlet("/PruebaLecturaExcelServlet")
@MultipartConfig(
        fileSizeThreshold = 1024 * 1024,
        maxFileSize = 10 * 1024 * 1024,
        maxRequestSize = 12 * 1024 * 1024
)
public class PruebaLecturaExcelServlet extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession sesion = request.getSession(false);

        if (sesion == null
                || sesion.getAttribute("usuario") == null) {

            response.sendRedirect(
                    request.getContextPath() + "/login.jsp"
            );
            return;
        }

        String rol = (String) sesion.getAttribute("rol");

        if (!"ADMINISTRADOR".equals(rol)
                && !"SUPERVISOR".equals(rol)) {

            response.sendError(403, "Acceso denegado.");
            return;
        }

        try {

            Part archivo = request.getPart("archivo");

            if (archivo == null || archivo.getSize() == 0) {
                throw new IOException(
                        "Selecciona un archivo Excel."
                );
            }

            String nombreArchivo = archivo.getSubmittedFileName();

            if (nombreArchivo == null
                    || !nombreArchivo.toLowerCase(Locale.ROOT)
                            .endsWith(".xlsx")) {

                throw new IOException(
                        "El archivo debe tener formato .xlsx."
                );
            }

            ExcelReaderService lector =
                    new ExcelReaderService();

            List<String> errores;

            // Validar estructura del Excel
            try (InputStream entrada = archivo.getInputStream()) {

                errores = lector.validarEstructura(entrada);
            }

            if (!errores.isEmpty()) {

                request.setAttribute("errores", errores);

                request.getRequestDispatcher(
                        "/pruebaLecturaExcel.jsp"
                ).forward(request, response);

                return;
            }

            // Leer registros del Excel
            List<RegistroExcel> registros;

            try (InputStream entrada = archivo.getInputStream()) {

                registros = lector.leerRegistros(entrada);
            }

            if (registros == null || registros.isEmpty()) {

                throw new IOException(
                        "El archivo no contiene registros para importar."
                );
            }

            // Ejecutar importación
            ImportacionResultadosService servicio =
                    new ImportacionResultadosService();

            errores = servicio.importar(
                    registros,
                    nombreArchivo
            );

            if (!errores.isEmpty()) {

                request.setAttribute("errores", errores);

                request.setAttribute(
                        "error",
                        "Importación rechazada. "
                        + "No se modificaron los resultados anteriores."
                );

                request.setAttribute("registros", registros);

                request.getRequestDispatcher(
                        "/pruebaLecturaExcel.jsp"
                ).forward(request, response);

                return;
            }

            // Mostrar información de la importación exitosa
            request.setAttribute(
                    "importacionExitosa",
                    true
            );

            request.setAttribute(
                    "registrosProcesados",
                    registros.size()
            );

            request.setAttribute(
                    "nombreArchivo",
                    nombreArchivo
            );

            request.setAttribute(
                    "registros",
                    registros
            );

        } catch (Exception e) {

            e.printStackTrace();

            request.setAttribute(
                    "error",
                    "No se pudo completar la importación: "
                    + e.getMessage()
            );
        }

        request.getRequestDispatcher(
                "/pruebaLecturaExcel.jsp"
        ).forward(request, response);
    }
}
