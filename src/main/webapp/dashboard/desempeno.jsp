<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="java.text.DecimalFormat"%>
<%@page import="com.dashboard.model.DesempenoColaborador"%>
<%
    List<DesempenoColaborador> desempenos =
        (List<DesempenoColaborador>) request.getAttribute("desempenos");

    String rol = (String) request.getAttribute("rol");
    Integer idPeriodo = (Integer) request.getAttribute("idPeriodo");
    String equipoSeleccionado =
        (String) request.getAttribute("equipoSeleccionado");
    String mensaje = (String) request.getAttribute("mensaje");

    if (desempenos == null) {
        desempenos = new java.util.ArrayList<DesempenoColaborador>();
    }

    DecimalFormat formato = new DecimalFormat("#,##0.00");

    double sumaPromedios = 0;
    for (DesempenoColaborador d : desempenos) {
        if (d.getPromedio() != null) {
            sumaPromedios += d.getPromedio().doubleValue();
        }
    }

    double promedioGeneral = desempenos.isEmpty()
        ? 0 : sumaPromedios / desempenos.size();

    int totalColaboradores = desempenos.size();

    String titulo = "Dashboard de desempeño";

    if ("COLABORADOR".equals(rol)) {
        titulo = "Mi desempeño";
    }

    String equipo = equipoSeleccionado == null
        ? "" : equipoSeleccionado;
%>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><%= titulo %> | Dashboard</title>

    <style>
        * {
            box-sizing: border-box;
            margin: 0;
            padding: 0;
            font-family: Arial, sans-serif;
        }

        body {
            background: #f4f6f9;
            color: #263238;
        }

        header {
            background: #172b4d;
            color: white;
            padding: 22px 35px;
        }

        header h1 {
            font-size: 24px;
            margin-bottom: 6px;
        }

        header p {
            color: #dce4ef;
            font-size: 13px;
        }

        .contenedor {
            max-width: 1400px;
            margin: 30px auto;
            padding: 0 25px;
        }

        .volver {
            display: inline-block;
            margin-bottom: 22px;
            color: #1769aa;
            text-decoration: none;
            font-weight: bold;
        }

        .volver:hover {
            text-decoration: underline;
        }

        .filtros {
            background: white;
            padding: 20px;
            border-radius: 10px;
            margin-bottom: 22px;
            display: flex;
            align-items: end;
            gap: 15px;
            flex-wrap: wrap;
            box-shadow: 0 2px 8px rgba(0,0,0,.05);
        }

        .campo {
            display: flex;
            flex-direction: column;
            gap: 7px;
        }

        .campo label {
            font-size: 13px;
            font-weight: bold;
        }

        .campo input {
            padding: 10px;
            border: 1px solid #ccd3dc;
            border-radius: 6px;
            min-width: 180px;
        }

        button {
            padding: 11px 20px;
            background: #1769aa;
            color: white;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            font-weight: bold;
        }

        button:hover {
            background: #10558c;
        }

        .indicadores {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
            gap: 18px;
            margin-bottom: 25px;
        }

        .tarjeta {
            background: white;
            padding: 22px;
            border-radius: 10px;
            box-shadow: 0 2px 8px rgba(0,0,0,.05);
        }

        .tarjeta h3 {
            color: #657386;
            font-size: 13px;
            font-weight: normal;
            margin-bottom: 12px;
        }

        .tarjeta .valor {
            font-size: 27px;
            font-weight: bold;
            color: #172b4d;
        }

        .tabla-contenedor {
            background: white;
            border-radius: 10px;
            padding: 22px;
            box-shadow: 0 2px 8px rgba(0,0,0,.05);
            overflow-x: auto;
        }

        .tabla-contenedor h2 {
            font-size: 18px;
            margin-bottom: 18px;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            white-space: nowrap;
            font-size: 13px;
        }

        th {
            background: #eaf0f7;
            color: #263b57;
            text-align: left;
            padding: 13px 10px;
        }

        td {
            padding: 12px 10px;
            border-bottom: 1px solid #e8edf2;
        }

        tbody tr:hover {
            background: #f7f9fc;
        }

        .bucket {
            font-weight: bold;
            color: #1769aa;
        }

        .mensaje {
            background: #fff8e5;
            border: 1px solid #f0d98a;
            color: #735c16;
            padding: 14px;
            border-radius: 7px;
            margin-bottom: 20px;
        }

        .vacio {
            text-align: center;
            padding: 35px;
            color: #657386;
        }

        @media (max-width: 600px) {
            header {
                padding: 20px;
            }

            .contenedor {
                padding: 0 12px;
            }

            .filtros {
                align-items: stretch;
            }

            .campo input {
                width: 100%;
            }
        }
    </style>
</head>

<body>

<header>
    <h1><%= titulo %></h1>
    <p>Consulta de resultados y métricas de desempeño</p>
</header>

<main class="contenedor">

    <a class="volver" href="<%=request.getContextPath()%>/inicio.jsp">
        &larr; Volver al inicio
    </a>

    <% if (mensaje != null && !mensaje.trim().isEmpty()) { %>
        <div class="mensaje"><%= mensaje %></div>
    <% } %>

    <% if (!"COLABORADOR".equals(rol)) { %>
        <form class="filtros"
              action="<%=request.getContextPath()%>/DashboardServlet"
              method="get">

            <div class="campo">
                <label for="periodo">ID del periodo</label>
                <input type="number" id="periodo" name="periodo"
                       min="1"
                       value="<%= idPeriodo == null ? "" : idPeriodo %>"
                       placeholder="Ej. 1">
            </div>

            <div class="campo">
                <label for="equipo">Equipo</label>
                <input type="text" id="equipo" name="equipo"
                       value="<%= equipo %>"
                       placeholder="Todos los equipos">
            </div>

            <button type="submit">Consultar</button>
        </form>
    <% } %>

    <section class="indicadores">

        <div class="tarjeta">
            <h3>Colaboradores consultados</h3>
            <div class="valor"><%= totalColaboradores %></div>
        </div>

        <div class="tarjeta">
            <h3>Promedio general</h3>
            <div class="valor"><%= formato.format(promedioGeneral) %></div>
        </div>

        <div class="tarjeta">
            <h3>Periodo consultado</h3>
            <div class="valor">
                <%= idPeriodo == null ? "N/D" : idPeriodo %>
            </div>
        </div>

    </section>

    <section class="tabla-contenedor">
        <h2>Resultados por colaborador</h2>

        <% if (desempenos.isEmpty()) { %>

            <div class="vacio">
                No hay resultados disponibles para el periodo seleccionado.
            </div>

        <% } else { %>

            <table>
                <thead>
                    <tr>
                        <th>Colaborador</th>
                        <th>Equipo</th>
                        <th>Cash 1-7</th>
                        <th>Points 1-7</th>
                        <th>Cash 8-30</th>
                        <th>Points 8-30</th>
                        <th>Cash 31-90</th>
                        <th>Points 31-90</th>
                        <th>PTP</th>
                        <th>PTP%</th>
                        <th>KPTP%</th>
                        <th>Promedio</th>
                        <th>Bucket</th>
                    </tr>
                </thead>

                <tbody>
                    <% for (DesempenoColaborador d : desempenos) { %>
                        <tr>
                            <td><%= d.getNombre() %></td>
                            <td><%= d.getEquipo() == null ? "N/D" : d.getEquipo() %></td>
                            <td><%= d.getCash1a7() == null ? "0.00" : formato.format(d.getCash1a7()) %></td>
                            <td><%= d.getPoints1a7() == null ? "0.00" : formato.format(d.getPoints1a7()) %></td>
                            <td><%= d.getCash8a30() == null ? "0.00" : formato.format(d.getCash8a30()) %></td>
                            <td><%= d.getPoints8a30() == null ? "0.00" : formato.format(d.getPoints8a30()) %></td>
                            <td><%= d.getCash31a90() == null ? "0.00" : formato.format(d.getCash31a90()) %></td>
                            <td><%= d.getPoints31a90() == null ? "0.00" : formato.format(d.getPoints31a90()) %></td>
                            <td><%= d.getPtp() == null ? "0.00" : formato.format(d.getPtp()) %></td>
                            <td><%= d.getPtpPorcentaje() == null ? "0.00" : formato.format(d.getPtpPorcentaje()) %></td>
                            <td><%= d.getKptp() == null ? "0.00" : formato.format(d.getKptp()) %></td>
                            <td><strong><%= d.getPromedio() == null ? "0.00" : formato.format(d.getPromedio()) %></strong></td>
                            <td class="bucket"><%= d.getBucket() %></td>
                        </tr>
                    <% } %>
                </tbody>
            </table>

        <% } %>
    </section>

</main>

</body>
</html>
