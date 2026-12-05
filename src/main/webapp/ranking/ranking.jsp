<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="java.math.BigDecimal"%>
<%@page import="java.math.RoundingMode"%>
<%@page import="java.text.DecimalFormat"%>
<%@page import="com.dashboard.model.Usuario"%>
<%@page import="com.dashboard.model.DesempenoColaborador"%>
<%@page import="com.dashboard.model.ResumenBucket"%>

<%!
    public String escaparHTML(String texto) {
        if (texto == null) {
            return "";
        }

        return texto.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }

    public String formato(BigDecimal valor) {
        if (valor == null) {
            return "0.00";
        }

        return new DecimalFormat("#,##0.00").format(valor);
    }

    public String formatoDinero(BigDecimal valor) {
        if (valor == null) {
            valor = BigDecimal.ZERO;
        }

        return "$" + new DecimalFormat("#,##0.00").format(valor);
    }

    public BigDecimal estimarDineroSiguientePunto(BigDecimal cash) {
        if (cash == null || cash.compareTo(BigDecimal.ZERO) <= 0) {
            return BigDecimal.ZERO;
        }

        return cash.multiply(new BigDecimal("0.10"))
                .setScale(2, RoundingMode.HALF_UP);
    }
%>

<%
    Usuario usuario = (Usuario) request.getAttribute("usuario");

    String rol = (String) request.getAttribute("rol");

    Integer idPeriodo = (Integer) request.getAttribute("idPeriodo");

    List<DesempenoColaborador> desempenos =
            (List<DesempenoColaborador>) request.getAttribute("desempenos");

    List<DesempenoColaborador> rankingGeneral =
            (List<DesempenoColaborador>) request.getAttribute("rankingGeneral");

    List<ResumenBucket> resumenBuckets =
            (List<ResumenBucket>) request.getAttribute("resumenBuckets");

    if (desempenos == null) {
        desempenos = new java.util.ArrayList<DesempenoColaborador>();
    }

    if (resumenBuckets == null) {
        resumenBuckets = new java.util.ArrayList<ResumenBucket>();
    }

    if (rankingGeneral == null) {
        rankingGeneral = new java.util.ArrayList<DesempenoColaborador>();
    }

    boolean esColaborador = "COLABORADOR".equals(rol);

    int totalColaboradores = 0;

    for (ResumenBucket resumen : resumenBuckets) {
        totalColaboradores += resumen.getCantidadColaboradores();
    }

    double porcentajeMaximo = 0;

    for (ResumenBucket resumen : resumenBuckets) {
        if (resumen.getCantidadColaboradores() > porcentajeMaximo) {
            porcentajeMaximo = resumen.getCantidadColaboradores();
        }
    }

    String nombreUsuario = usuario == null
            ? "" : usuario.getNombre();

    DesempenoColaborador propio =
            desempenos.isEmpty() ? null : desempenos.get(0);
%>

<!DOCTYPE html>
<html lang="es">

<head>

    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>
        <%=esColaborador ? "Mi desempeño" : "Ranking general"%> | Dashboard
    </title>

    <style>

        * {
            box-sizing: border-box;
            margin: 0;
            padding: 0;
            font-family: Arial, sans-serif;
        }

        body {
            background: #f2f4f7;
            color: #263238;
        }

        /* ENCABEZADO */

        header {
            background: #fc4b08;
            color: white;
            padding: 22px 30px;
            display: flex;
            justify-content: space-between;
            align-items: center;
            flex-wrap: wrap;
            gap: 15px;
        }

        header h1 {
            font-size: 24px;
            margin-bottom: 5px;
        }

        header p {
            font-size: 13px;
            color: #fff0e9;
        }

        .salir {
            color: white;
            text-decoration: none;
            background: #d83d05;
            padding: 11px 17px;
            border-radius: 6px;
            font-weight: bold;
        }

        .salir:hover {
            background: #bd3404;
        }

        .contenedor {
            max-width: 1450px;
            margin: 30px auto;
            padding: 0 25px;
        }

        .volver {
            display: inline-block;
            margin-bottom: 22px;
            color: #fc4b08;
            text-decoration: none;
            font-weight: bold;
        }

        /* BIENVENIDA */

        .bienvenida {
            background: white;
            padding: 24px 26px;
            border-radius: 10px;
            margin-bottom: 25px;
            box-shadow: 0 3px 12px rgba(0,0,0,.05);
            border-left: 5px solid #fc4b08;
        }

        .bienvenida h2 {
            margin-bottom: 8px;
            color: #142d4e;
        }

        .bienvenida p {
            color: #657386;
            font-size: 14px;
        }

        .seccion-titulo {
            font-size: 20px;
            margin-bottom: 17px;
            color: #142d4e;
        }

        /* PANELES */

        .paneles {
            display: grid;
            grid-template-columns: repeat(2, minmax(0, 1fr));
            gap: 20px;
            margin-bottom: 28px;
        }

        .panel {
            background: white;
            border-radius: 10px;
            padding: 23px;
            box-shadow: 0 3px 12px rgba(0,0,0,.05);
            min-width: 0;
        }

        .panel h3 {
            color: #fc4b08;
            font-size: 17px;
            margin-bottom: 8px;
        }

        .descripcion {
            color: #6b7785;
            font-size: 13px;
            line-height: 1.5;
            margin-bottom: 20px;
        }

        /* BUCKETS */

        .bucket-item {
            margin-bottom: 17px;
        }

        .bucket-encabezado {
            display: flex;
            justify-content: space-between;
            gap: 10px;
            margin-bottom: 7px;
            font-size: 13px;
        }

        .barra-fondo {
            height: 10px;
            background: #e9edf3;
            border-radius: 10px;
            overflow: hidden;
        }

        .barra {
            height: 100%;
            background: #fc4b08;
            border-radius: 10px;
        }

        .promedio-bucket {
            color: #142d4e;
            font-weight: bold;
        }

        /* TARJETAS CASH */

        .cash-lista {
            display: grid;
            gap: 12px;
        }

        .cash-item {
            background: white;
            border: 1px solid #e8edf2;
            border-radius: 8px;
            padding: 17px;
            box-shadow: 0 2px 8px rgba(0,0,0,.04);
        }

        .cash-item h4 {
            color: #142d4e;
            margin-bottom: 13px;
            font-size: 15px;
        }

        .cash-item p {
            color: #657386;
            font-size: 13px;
            line-height: 1.7;
            margin-bottom: 7px;
        }

        .cash-item p strong {
            color: #142d4e;
        }

        .pendiente {
            color: #8a6514 !important;
            font-weight: bold;
            margin-top: 8px;
        }

        /* TABLAS */

        .tabla-panel {
            background: white;
            padding: 23px;
            border-radius: 10px;
            box-shadow: 0 3px 12px rgba(0,0,0,.05);
            margin-bottom: 30px;
        }

        .tabla-panel h3 {
            margin-bottom: 18px;
            color: #fc4b08;
        }

        .tabla-contenedor {
            overflow-x: auto;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            white-space: nowrap;
            font-size: 13px;
        }

        th {
            background: #fff0e9;
            color: #8f2b08;
            text-align: left;
            padding: 13px 10px;
        }

        td {
            padding: 12px 10px;
            border-bottom: 1px solid #e8edf2;
        }

        tbody tr:hover {
            background: #fff8f5;
        }

        .bucket-etiqueta {
            display: inline-block;
            background: white;
            color: #142d4e;
            border: 1px solid #dce3eb;
            padding: 5px 10px;
            border-radius: 5px;
            font-weight: bold;
        }

        .promedio {
            font-weight: bold;
            color: #142d4e;
        }

        .fila-propia {
            background: #fff5f0;
            font-weight: bold;
        }

        .fila-propia td:first-child {
            border-left: 4px solid #fc4b08;
        }

        /* FILTROS */

        .filtros {
            display: flex;
            gap: 12px;
            align-items: end;
            flex-wrap: wrap;
            margin-bottom: 20px;
        }

        .filtros label {
            display: block;
            font-size: 13px;
            font-weight: bold;
            margin-bottom: 7px;
        }

        .filtros input {
            padding: 10px;
            border: 1px solid #ccd3dc;
            border-radius: 6px;
            width: 160px;
        }

        .filtros button {
            background: #fc4b08;
            color: white;
            border: none;
            padding: 11px 18px;
            border-radius: 6px;
            cursor: pointer;
            font-weight: bold;
        }

        .filtros button:hover {
            background: #d83d05;
        }

        .vacio {
            text-align: center;
            padding: 30px;
            color: #657386;
        }

        /* CLASIFICACIÓN DEL COLABORADOR */

        .tarjeta-bucket {
            background: white;
            color: #142d4e;
            padding: 27px;
            border-radius: 12px;
            margin-bottom: 24px;
            box-shadow: 0 3px 12px rgba(0,0,0,.05);
            border-left: 5px solid #fc4b08;
        }

        .tarjeta-bucket p {
            font-size: 14px;
            color: #657386;
            margin-bottom: 10px;
        }

        .tarjeta-bucket h2 {
            font-size: 35px;
            color: #142d4e;
            background: transparent;
            display: inline-block;
            padding: 0;
        }

        .tarjeta-bucket .equipo {
            margin-top: 12px;
            font-size: 13px;
        }

        /* INDICADORES PERSONALES */

        .indicadores-titulo {
            font-size: 19px;
            margin-bottom: 16px;
            color: #142d4e;
        }

        .resumen-personal {
            display: grid;
            grid-template-columns: repeat(2, minmax(0, 1fr));
            gap: 16px;
            margin-bottom: 28px;
        }

        .indicador {
            background: white;
            padding: 22px;
            border-radius: 10px;
            box-shadow: 0 3px 12px rgba(0,0,0,.05);
            border-bottom: 3px solid #fc4b08;
        }

        .indicador p {
            color: #657386;
            font-size: 13px;
            margin-bottom: 12px;
        }

        .indicador strong {
            font-size: 27px;
            color: #142d4e;
        }

        .indicador.principal {
            grid-column: 1 / -1;
            background: white;
        }

        .indicador.principal p {
            color: #657386;
        }

        .indicador.principal strong {
            font-size: 32px;
            color: #142d4e;
        }

        .periodo {
            color: #657386;
            font-size: 13px;
            margin-top: 8px;
        }

        .panel-personal {
            margin-bottom: 28px;
        }

        .panel-personal .tarjeta-bucket {
            margin-bottom: 20px;
        }

        .panel-personal .resumen-personal {
            margin-bottom: 20px;
        }

        /* POINTS CASH EN NARANJA */

        .points-cash {
            color: #fc4b08 !important;
            font-size: 22px !important;
            font-weight: bold;
        }

        /* NOTA IMPORTANTE */

        .nota-estimacion {
            background: white;
            border: 1px solid #e8edf2;
            border-left: 4px solid #142d4e;
            color: #263b57;
            padding: 14px;
            border-radius: 6px;
            font-size: 12px;
            line-height: 1.6;
            margin-top: 15px;
        }

        /* RESPONSIVE */

        @media(max-width: 850px) {
            .paneles {
                grid-template-columns: 1fr;
            }
        }

        @media(max-width: 600px) {
            header {
                padding: 18px;
            }

            .contenedor {
                padding: 0 13px;
            }

            .panel, .tabla-panel {
                padding: 17px;
            }

            .resumen-personal {
                grid-template-columns: 1fr;
            }

            .indicador.principal {
                grid-column: auto;
            }
        }

    </style>

</head>

<body>

<header>

    <div>
        <h1>
            <%=esColaborador ? "Mi desempeño" : "Dashboard de desempeño"%>
        </h1>

        <p>
            <%=esColaborador
                ? "Consulta tus resultados e indicadores"
                : "Ranking y análisis general de resultados"%>
        </p>
    </div>

    <a class="salir"
       href="<%=request.getContextPath()%>/CerrarSesionServlet">
        Cerrar sesión
    </a>

</header>

<main class="contenedor">

    <% if (!esColaborador) { %>

        <a class="volver"
           href="<%=request.getContextPath()%>/dashboard/inicio.jsp">
            &larr; Volver al inicio
        </a>

    <% } %>

    <section class="bienvenida">

        <h2>
            ¡Hola, <%=escaparHTML(nombreUsuario)%>!
        </h2>

        <p>
            Rol: <strong><%=escaparHTML(rol)%></strong>
            &nbsp; | &nbsp;
            Periodo consultado:
            <strong><%=idPeriodo == null ? "Sin registros" : idPeriodo%></strong>
        </p>

    </section>

    <% if (esColaborador) { %>

        <% if (propio == null) { %>

            <section class="tabla-panel">
                <div class="vacio">
                    No tienes resultados registrados para el periodo seleccionado.
                </div>
            </section>

        <% } else { %>

            <section class="paneles">

                <!-- PANEL IZQUIERDO: DESEMPEÑO PERSONAL -->

                <div class="panel panel-personal">

                    <h3>Mi desempeño</h3>

                    <p class="descripcion">
                        Resumen de tus resultados e indicadores del periodo consultado.
                    </p>

                    <section class="tarjeta-bucket">

                        <p>Tu clasificación actual</p>

                        <h2>Bucket <%=propio.getBucket()%></h2>

                        <p class="equipo">
                            Equipo: <%=escaparHTML(propio.getEquipo())%>
                        </p>

                        <p class="periodo">
                            Periodo: <%=idPeriodo%>
                        </p>

                    </section>

                    <h2 class="indicadores-titulo">
                        Promedios e indicadores
                    </h2>

                    <section class="resumen-personal">

                        <div class="indicador principal">
                            <p>Promedio general</p>
                            <strong><%=formato(propio.getPromedio())%></strong>
                        </div>

                        <div class="indicador">
                            <p>PTP%</p>
                            <strong><%=formato(propio.getPtpPorcentaje())%></strong>
                        </div>

                        <div class="indicador">
                            <p>KPTP%</p>
                            <strong><%=formato(propio.getKptp())%></strong>
                        </div>

                        <div class="indicador">
                            <p>PTP</p>
                            <strong><%=formato(propio.getPtp())%></strong>
                        </div>

                    </section>

                </div>

                <!-- PANEL DERECHO: MONTO PARA SUBIR DE PUNTO -->

                <div class="panel">

                    <h3>Monto para subir de punto</h3>

                    <p class="descripcion">
                        Consulta tu Cash actual, el monto para subir de punto
                        y los Points Cash obtenidos en cada indicador.
                    </p>

                    <div class="cash-lista">

                        <div class="cash-item">

                            <h4>Cash de 1 a 7 días</h4>

                            <p>
                                Cash actual:
                                <strong>
                                    <%=formatoDinero(propio.getCash1a7())%>
                                </strong>
                            </p>

                            <p>
                                Monto para subir de punto:
                                <strong>
                                    <%=formatoDinero(
                                        estimarDineroSiguientePunto(propio.getCash1a7())
                                    )%>
                                </strong>
                            </p>

                            <p>
                                Points Cash:
                                <strong class="points-cash">
                                    <%=formato(propio.getPoints1a7())%>
                                </strong>
                            </p>

                        </div>

                        <div class="cash-item">

                            <h4>Cash de 8 a 30 días</h4>

                            <p>
                                Cash actual:
                                <strong>
                                    <%=formatoDinero(propio.getCash8a30())%>
                                </strong>
                            </p>

                            <p>
                                Monto para subir de punto:
                                <strong>
                                    <%=formatoDinero(
                                        estimarDineroSiguientePunto(propio.getCash8a30())
                                    )%>
                                </strong>
                            </p>

                            <p>
                                Points Cash:
                                <strong class="points-cash">
                                    <%=formato(propio.getPoints8a30())%>
                                </strong>
                            </p>

                        </div>

                        <div class="cash-item">

                            <h4>Cash de 31 a 90 días</h4>

                            <p>
                                Cash actual:
                                <strong>
                                    <%=formatoDinero(propio.getCash31a90())%>
                                </strong>
                            </p>

                            <p>
                                Monto para subir de punto:
                                <strong>
                                    <%=formatoDinero(
                                        estimarDineroSiguientePunto(propio.getCash31a90())
                                    )%>
                                </strong>
                            </p>

                            <p>
                                Points Cash:
                                <strong class="points-cash">
                                    <%=formato(propio.getPoints31a90())%>
                                </strong>
                            </p>

                        </div>

                    </div>

                    <div class="nota-estimacion">

                        <strong>Importante:</strong>
                        Recuerda que estos montos pueden aumentar cada día,
                        por lo que es recomendable realizar una recuperación
                        mayor a la actual para mantener o mejorar tu puntuación.

                    </div>

                </div>

            </section>

            <!-- RANKING GENERAL DEL COLABORADOR -->

            <section class="tabla-panel">

                <h3>Ranking general de colaboradores</h3>

                <p class="descripcion">
                    Consulta los resultados de todos los colaboradores
                    registrados en el periodo. Tu registro aparece resaltado.
                </p>

                <% if (rankingGeneral.isEmpty()) { %>

                    <div class="vacio">
                        No hay resultados disponibles para el ranking general de este periodo.
                    </div>

                <% } else { %>

                    <div class="tabla-contenedor">

                        <table>

                            <thead>

                                <tr>
                                    <th>Bucket</th>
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
                                </tr>

                            </thead>

                            <tbody>

                                <% for (DesempenoColaborador d : rankingGeneral) {

                                    boolean esFilaPropia =
                                        propio.getIdColaborador()
                                        == d.getIdColaborador();

                                %>

                                    <tr class="<%=esFilaPropia ? "fila-propia" : ""%>">

                                        <td>
                                            <span class="bucket-etiqueta">
                                                <%=d.getBucket()%>
                                            </span>
                                        </td>

                                        <td>
                                            <%=escaparHTML(d.getNombre())%><%=esFilaPropia ? " (Tú)" : ""%>
                                        </td>

                                        <td>
                                            <%=escaparHTML(d.getEquipo())%>
                                        </td>

                                        <td><%=formato(d.getCash1a7())%></td>
                                        <td><%=formato(d.getPoints1a7())%></td>

                                        <td><%=formato(d.getCash8a30())%></td>
                                        <td><%=formato(d.getPoints8a30())%></td>

                                        <td><%=formato(d.getCash31a90())%></td>
                                        <td><%=formato(d.getPoints31a90())%></td>

                                        <td><%=formato(d.getPtp())%></td>
                                        <td><%=formato(d.getPtpPorcentaje())%></td>
                                        <td><%=formato(d.getKptp())%></td>

                                        <td class="promedio">
                                            <%=formato(d.getPromedio())%>
                                        </td>

                                    </tr>

                                <% } %>

                            </tbody>

                        </table>

                    </div>

                <% } %>

            </section>

        <% } %>

    <% } else { %>

        <!-- VISTA DE ADMINISTRADOR Y SUPERVISOR -->

        <form class="filtros"
              action="<%=request.getContextPath()%>/RankingServlet"
              method="get">

            <div>

                <label for="periodo">
                    Consultar periodo por ID
                </label>

                <input type="number"
                       id="periodo"
                       name="periodo"
                       min="1"
                       value="<%=idPeriodo == null ? "" : idPeriodo%>"
                       placeholder="Ej. 1">

            </div>

            <button type="submit">
                Consultar ranking
            </button>

        </form>

        <h2 class="seccion-titulo">
            Resumen de buckets y promedios
        </h2>

        <section class="paneles">

            <!-- RESUMEN DE BUCKETS -->

            <div class="panel">

                <h3>Buckets y promedios</h3>

                <p class="descripcion">
                    Distribución de colaboradores y promedio de puntuación
                    correspondiente a cada bucket.
                </p>

                <% if (resumenBuckets.isEmpty()) { %>

                    <div class="vacio">
                        No hay información de buckets para este periodo.
                    </div>

                <% } else { %>

                    <% for (ResumenBucket resumen : resumenBuckets) {

                        int cantidad = resumen.getCantidadColaboradores();

                        int ancho = porcentajeMaximo == 0 ? 0 :
                            (int) Math.round(
                                cantidad * 100.0 / porcentajeMaximo
                            );

                    %>

                        <div class="bucket-item">

                            <div class="bucket-encabezado">

                                <strong>
                                    Bucket <%=resumen.getBucket()%>
                                </strong>

                                <span>

                                    <%=cantidad%> colaboradores

                                    &nbsp; | &nbsp;

                                    <span class="promedio-bucket">
                                        <%=formato(resumen.getPromedio())%>
                                    </span>

                                </span>

                            </div>

                            <div class="barra-fondo">

                                <div class="barra"
                                     style="width:<%=ancho%>%">
                                </div>

                            </div>

                        </div>

                    <% } %>

                    <p class="descripcion">

                        Total de colaboradores:
                        <strong><%=totalColaboradores%></strong>

                    </p>

                <% } %>

            </div>

            <!-- UMBRALES DE PUNTUACIÓN -->

            <div class="panel">

                <h3>Dinero necesario para subir al siguiente punto</h3>

                <p class="descripcion">
                    Para calcular el importe adicional necesario
                    se requieren los umbrales oficiales de puntuación
                    de cada indicador Cash.
                </p>

                <div class="cash-lista">

                    <div class="cash-item">

                        <h4>Cash de 1 a 7 días</h4>

                        <p class="pendiente">
                            Pendiente de configurar los umbrales oficiales.
                        </p>

                    </div>

                    <div class="cash-item">

                        <h4>Cash de 8 a 30 días</h4>

                        <p class="pendiente">
                            Pendiente de configurar los umbrales oficiales.
                        </p>

                    </div>

                    <div class="cash-item">

                        <h4>Cash de 31 a 90 días</h4>

                        <p class="pendiente">
                            Pendiente de configurar los umbrales oficiales.
                        </p>

                    </div>

                </div>

            </div>

        </section>

        <!-- RANKING DE ADMINISTRADOR Y SUPERVISOR -->

        <section class="tabla-panel">

            <h3>Ranking general</h3>

            <% if (desempenos.isEmpty()) { %>

                <div class="vacio">
                    No hay resultados disponibles para el periodo seleccionado.
                </div>

            <% } else { %>

                <div class="tabla-contenedor">

                    <table>

                        <thead>

                            <tr>
                                <th>Bucket</th>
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
                            </tr>

                        </thead>

                        <tbody>

                            <% for (DesempenoColaborador d : desempenos) { %>

                                <tr>

                                    <td>
                                        <span class="bucket-etiqueta">
                                            <%=d.getBucket()%>
                                        </span>
                                    </td>

                                    <td>
                                        <%=escaparHTML(d.getNombre())%>
                                    </td>

                                    <td>
                                        <%=escaparHTML(d.getEquipo())%>
                                    </td>

                                    <td><%=formato(d.getCash1a7())%></td>
                                    <td><%=formato(d.getPoints1a7())%></td>

                                    <td><%=formato(d.getCash8a30())%></td>
                                    <td><%=formato(d.getPoints8a30())%></td>

                                    <td><%=formato(d.getCash31a90())%></td>
                                    <td><%=formato(d.getPoints31a90())%></td>

                                    <td><%=formato(d.getPtp())%></td>
                                    <td><%=formato(d.getPtpPorcentaje())%></td>
                                    <td><%=formato(d.getKptp())%></td>

                                    <td class="promedio">
                                        <%=formato(d.getPromedio())%>
                                    </td>

                                </tr>

                            <% } %>

                        </tbody>

                    </table>

                </div>

            <% } %>

        </section>

    <% } %>

</main>

</body>
</html>
