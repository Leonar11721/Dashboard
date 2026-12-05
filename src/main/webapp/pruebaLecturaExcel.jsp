<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="com.dashboard.service.importacion.RegistroExcel"%>
<%@page import="java.math.BigDecimal"%>

<%!
    public String escapar(String texto) {
        if (texto == null) return "";

        return texto.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }

    public String mostrar(BigDecimal valor) {
        return valor == null ? "-" : valor.toPlainString();
    }
%>

<%
    HttpSession sesion = request.getSession(false);

    if (sesion == null
            || sesion.getAttribute("usuario") == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    String rol = (String) sesion.getAttribute("rol");

    if (!"ADMINISTRADOR".equals(rol)
            && !"SUPERVISOR".equals(rol)) {
        response.sendError(403, "Acceso denegado.");
        return;
    }

    List<RegistroExcel> registros =
            (List<RegistroExcel>) request.getAttribute("registros");

    List<String> errores =
            (List<String>) request.getAttribute("errores");

    String error = (String) request.getAttribute("error");

    String nombreArchivo =
            (String) request.getAttribute("nombreArchivo");

    Boolean importacionExitosa =
            (Boolean) request.getAttribute("importacionExitosa");

    Integer registrosProcesados =
            (Integer) request.getAttribute("registrosProcesados");
%>

<!DOCTYPE html>
<html lang="es">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Importación de resultados | Dashboard</title>

    <style>
        * {
            box-sizing: border-box;
        }

        body {
            margin: 0;
            padding: 30px;
            font-family: Arial, sans-serif;
            background: #f2f4f7;
        }

        .contenedor {
            max-width: 1250px;
            margin: auto;
        }

        .panel {
            background: white;
            padding: 25px;
            border-radius: 10px;
            margin-bottom: 25px;
            box-shadow: 0 3px 12px rgba(0,0,0,.06);
        }

        h1, h2 {
            color: #222;
        }

        .descripcion {
            color: #666;
            line-height: 1.6;
        }

        input {
            padding: 12px;
            margin: 15px 0;
            width: 100%;
        }

        button {
            padding: 12px 20px;
            background: #174ea6;
            color: white;
            border: none;
            border-radius: 6px;
            cursor: pointer;
        }

        button:hover {
            background: #123d82;
        }

        .mensaje {
            padding: 15px;
            border-radius: 6px;
            margin-bottom: 15px;
            line-height: 1.6;
        }

        .error {
            background: #ffe5e5;
            color: #a00000;
        }

        .correcto {
            background: #e6f4ea;
            color: #216e39;
        }

        .tabla-contenedor {
            overflow-x: auto;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            font-size: 13px;
            white-space: nowrap;
        }

        th, td {
            padding: 11px;
            border: 1px solid #ddd;
            text-align: center;
        }

        th {
            background: #174ea6;
            color: white;
        }

        td:first-child {
            text-align: left;
        }

        .dato {
            margin: 5px 0;
        }
    </style>
</head>

<body>

<div class="contenedor">

    <section class="panel">

        <h1>Importación de resultados</h1>

        <p class="descripcion">
            Selecciona el archivo Performance_Ranking.xlsx
            para importar los resultados diarios de los colaboradores.
            El sistema validará los registros antes de guardar
            la información en la base de datos.
        </p>

        <form action="<%=request.getContextPath()%>/PruebaLecturaExcelServlet"
              method="POST"
              enctype="multipart/form-data">

            <input type="file"
                   name="archivo"
                   accept=".xlsx"
                   required>

            <button type="submit">
                Importar resultados
            </button>

        </form>

    </section>

    <% if (Boolean.TRUE.equals(importacionExitosa)) { %>

        <section class="panel">

            <div class="mensaje correcto">

                <h2>Importación exitosa</h2>

                <p>
                    Los resultados se guardaron correctamente
                    en la base de datos.
                </p>

                <p class="dato">
                    <strong>Archivo:</strong>
                    <%=escapar(nombreArchivo)%>
                </p>

                <p class="dato">
                    <strong>Colaboradores procesados:</strong>
                    <%=registrosProcesados == null ? 0 : registrosProcesados%>
                </p>

                <p>
                    El periodo diario fue registrado o actualizado
                    correctamente.
                </p>

            </div>

        </section>

    <% } %>

    <% if (error != null) { %>

        <section class="panel">

            <div class="mensaje error">
                <strong>Importación no completada</strong>
                <br>
                <%=escapar(error)%>
                <br><br>
                No se deben considerar actualizados los resultados
                anteriores.
            </div>

        </section>

    <% } %>

    <% if (errores != null && !errores.isEmpty()) { %>

        <section class="panel">

            <h2>Detalles de los errores</h2>

            <% for (String mensaje : errores) { %>

                <div class="mensaje error">
                    <%=escapar(mensaje)%>
                </div>

            <% } %>

        </section>

    <% } %>

    <% if (registros != null && !registros.isEmpty()) { %>

        <section class="panel">

            <h2>Resultados encontrados</h2>

            <div class="tabla-contenedor">

                <table>

                    <thead>
                        <tr>
                            <th>Nombre</th>
                            <th>Cash 1-7</th>
                            <th>Cash 8-30</th>
                            <th>Cash 31-90</th>
                            <th>Points 1-7</th>
                            <th>Points 8-30</th>
                            <th>Points 31-90</th>
                            <th>PTP</th>
                            <th>KPTP%</th>
                            <th>PTP%</th>
                            <th>Points</th>
                            <th>Bucket</th>
                        </tr>
                    </thead>

                    <tbody>

                        <% for (RegistroExcel r : registros) { %>

                            <tr>
                                <td><%=escapar(r.getNombre())%></td>
                                <td><%=mostrar(r.getCash1a7())%></td>
                                <td><%=mostrar(r.getCash8a30())%></td>
                                <td><%=mostrar(r.getCash31a90())%></td>
                                <td><%=mostrar(r.getPoints1a7())%></td>
                                <td><%=mostrar(r.getPoints8a30())%></td>
                                <td><%=mostrar(r.getPoints31a90())%></td>
                                <td><%=mostrar(r.getPtp())%></td>
                                <td><%=mostrar(r.getKptp())%></td>
                                <td><%=mostrar(r.getPtpPorcentaje())%></td>
                                <td><%=mostrar(r.getPoints())%></td>
                                <td><%=r.getBucket() == null ? "-" : r.getBucket()%></td>
                            </tr>

                        <% } %>

                    </tbody>

                </table>

            </div>

        </section>

    <% } %>

</div>

</body>
</html>
