<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.dashboard.model.Usuario"%>

<%
    Usuario usuario = (Usuario) session.getAttribute("usuario");

    if (usuario == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    if (!"ADMINISTRADOR".equals(usuario.getRol())) {
        response.sendError(403, "Acceso denegado.");
        return;
    }

    String registro = request.getParameter("registro");
    String supervisor = request.getParameter("supervisor");
    String cuenta = request.getParameter("cuenta");
%>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Administración de usuarios</title>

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
            padding: 22px 35px;
        }

        header h1 {
            margin: 0;
        }

        main {
            padding: 35px;
        }

        .panel {
            background: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 3px 12px rgba(0,0,0,0.07);
        }

        .panel h2 {
            margin-top: 0;
            color: #222;
        }

        .descripcion {
            color: #666;
            margin-bottom: 25px;
        }

        .acciones {
            display: flex;
            gap: 15px;
            flex-wrap: wrap;
        }

        .boton {
            display: inline-block;
            padding: 12px 20px;
            border-radius: 6px;
            background: #174ea6;
            color: white;
            text-decoration: none;
        }

        .boton:hover {
            background: #123d82;
        }

        .volver {
            display: inline-block;
            margin-top: 25px;
            color: #174ea6;
            text-decoration: none;
        }

        .mensaje {
            padding: 12px;
            margin-bottom: 20px;
            border-radius: 6px;
            background: #e6f4ea;
            color: #216e39;
        }
    </style>
</head>

<body>

    <header>
        <h1>Administración de usuarios</h1>
    </header>

    <main>

        <section class="panel">

            <h2>Gestión de usuarios</h2>

            <p class="descripcion">
                Desde este módulo podrás administrar las cuentas
                de colaboradores y supervisores del sistema.
            </p>

            <% if ("exitoso".equals(registro)) { %>
                <div class="mensaje">
                    El colaborador se registró correctamente.
                </div>
            <% } %>

            <% if ("exitoso".equals(supervisor)) { %>
                <div class="mensaje">
                    El supervisor se registró correctamente.
                </div>
            <% } %>

            <% if ("exitoso".equals(cuenta)) { %>
                <div class="mensaje">
                    La cuenta se asignó correctamente al colaborador.
                </div>
            <% } %>

            <div class="acciones">

                <a href="<%=request.getContextPath()%>/admin/registrar.jsp"
                   class="boton">
                    Registrar colaborador
                </a>

                <a href="<%=request.getContextPath()%>/admin/registrarSupervisor.jsp"
                   class="boton">
                    Registrar supervisor
                </a>

                <a href="<%=request.getContextPath()%>/ListarColaboradoresSinCuentaServlet"
                   class="boton">
                    Asignar cuenta a colaborador existente
                </a>

                <a href="<%=request.getContextPath()%>/UsuarioListadoServlet"
                   class="boton">
                    Consultar usuarios
                </a>

            </div>

            <a href="<%=request.getContextPath()%>/dashboard/inicio.jsp"
               class="volver">
                ← Volver al Dashboard
            </a>

        </section>

    </main>

</body>
</html>
