
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.dashboard.model.Usuario"%>

<%
    Usuario usuario = (Usuario) session.getAttribute("usuario");

    if (usuario == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    String rol = usuario.getRol();
    String nombre = usuario.getNombre();
    String contexto = request.getContextPath();
    String dashboardUrl = contexto + "/DashboardServlet";
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Dashboard | Inicio</title>

    <style>
        * {
            box-sizing: border-box;
        }

        body {
            margin: 0;
            font-family: Arial, sans-serif;
            background: #f2f4f7;
        }

        header {
            background: #174ea6;
            color: white;
            padding: 20px 30px;
            display: flex;
            justify-content: space-between;
            align-items: center;
            flex-wrap: wrap;
            gap: 15px;
        }

        header h1 {
            margin: 0;
        }

        .salir {
            color: white;
            text-decoration: none;
            background: #123d82;
            padding: 10px 16px;
            border-radius: 6px;
        }

        .salir:hover {
            background: #0d326d;
        }

        .contenido {
            padding: 30px;
        }

        .bienvenida {
            background: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 3px 12px rgba(0,0,0,0.07);
        }

        .bienvenida h2 {
            color: #222;
        }

        .rol {
            color: #174ea6;
            font-weight: bold;
        }

        .tarjetas {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(230px, 1fr));
            gap: 20px;
            margin-top: 25px;
        }

        .tarjeta {
            background: white;
            padding: 25px;
            border-radius: 10px;
            box-shadow: 0 3px 12px rgba(0,0,0,0.07);
        }

        .tarjeta h3 {
            color: #174ea6;
        }

        .tarjeta p {
            color: #555;
        }

        .enlace {
            display: inline-block;
            margin-top: 10px;
            color: #174ea6;
            text-decoration: none;
            font-weight: bold;
        }

        .enlace:hover {
            text-decoration: underline;
        }

        .seccion {
            margin-top: 30px;
        }

        @media(max-width: 600px) {
            .contenido {
                padding: 15px;
            }

            .bienvenida {
                padding: 20px;
            }

            header {
                padding: 18px;
            }
        }
    </style>
</head>

<body>

    <header>

        <h1>Dashboard</h1>

        <a class="salir"
           href="<%=contexto%>/CerrarSesionServlet">
            Cerrar sesión
        </a>

    </header>

    <main class="contenido">

        <section class="bienvenida">

            <h2>
                ¡Bienvenido, <%=nombre%>!
            </h2>

            <p>Has iniciado sesión correctamente.</p>

            <p>
                Rol:
                <span class="rol"><%=rol%></span>
            </p>

        </section>

        <% if ("ADMINISTRADOR".equals(rol)) { %>

            <section class="seccion">

                <h2>Administración del sistema</h2>

                <div class="tarjetas">

                    <div class="tarjeta">
                        <h3>Usuarios</h3>
                        <p>Registra y administra las cuentas del sistema.</p>

                        <a class="enlace"
                           href="<%=contexto%>/admin/usuarios.jsp">
                            Administrar usuarios →
                        </a>
                    </div>

                    <div class="tarjeta">
                        <h3>Indicadores</h3>
                        <p>Consulta y administra las métricas de desempeño.</p>
                    </div>

                    <div class="tarjeta">
                        <h3>Reglas de puntuación</h3>
                        <p>Configura los criterios de evaluación.</p>
                    </div>

                    <div class="tarjeta">
                        <h3>Importación</h3>
                        <p>Administra la carga de resultados.</p>

                        <a class="enlace"
                           href="<%=contexto%>/pruebaLecturaExcel.jsp">
                            Consultar importación →
                        </a>
                    </div>

                    <div class="tarjeta">
                        <h3>Desempeño general</h3>
                        <p>Consulta los resultados, indicadores, promedios y buckets de los colaboradores.</p>

                        <a class="enlace" href="<%=dashboardUrl%>">
                            Abrir dashboard →
                        </a>
                    </div>

                </div>

            </section>

        <% } else if ("SUPERVISOR".equals(rol)) { %>

            <section class="seccion">

                <h2>Panel de supervisión</h2>

                <div class="tarjetas">

                    <div class="tarjeta">
                        <h3>Desempeño del equipo</h3>
                        <p>Consulta los resultados de los colaboradores y sus indicadores.</p>

                        <a class="enlace" href="<%=dashboardUrl%>">
                            Consultar desempeño →
                        </a>
                    </div>

                    <div class="tarjeta">
                        <h3>Ranking</h3>
                        <p>Consulta la clasificación de los colaboradores.</p>
                    </div>

                    <div class="tarjeta">
                        <h3>Importación</h3>
                        <p>Consulta las opciones de carga de resultados.</p>

                        <a class="enlace"
                           href="<%=contexto%>/pruebaLecturaExcel.jsp">
                            Consultar importación →
                        </a>
                    </div>

                </div>

            </section>

        <% } else if ("COLABORADOR".equals(rol)) { %>

            <section class="seccion">

                <h2>Mi espacio de trabajo</h2>

                <div class="tarjetas">

                    <div class="tarjeta">
                        <h3>Mi desempeño</h3>
                        <p>Consulta tus indicadores, resultados, promedio y bucket.</p>

                        <a class="enlace" href="<%=dashboardUrl%>">
                            Consultar mi desempeño →
                        </a>
                    </div>

                    <div class="tarjeta">
                        <h3>Ranking</h3>
                        <p>Consulta tu posición dentro del ranking.</p>
                    </div>

                    <div class="tarjeta">
                        <h3>Historial</h3>
                        <p>Consulta tus resultados anteriores.</p>
                    </div>

                </div>

            </section>

        <% } %>

    </main>

</body>
</html>
