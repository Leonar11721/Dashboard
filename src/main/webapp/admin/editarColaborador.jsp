<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.dashboard.model.Colaborador"%>

<%!
    private String escapar(String texto) {
        if (texto == null) {
            return "";
        }

        return texto.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
%>

<%
    if (session.getAttribute("usuario") == null
            || !"ADMINISTRADOR".equals(session.getAttribute("rol"))) {

        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    Colaborador colaborador =
            (Colaborador) request.getAttribute("colaborador");

    String correo = (String) request.getAttribute("correo");

    if (colaborador == null || correo == null) {
        response.sendRedirect(
                request.getContextPath() + "/UsuarioListadoServlet");
        return;
    }

    String error = request.getParameter("error");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Editar colaborador | Dashboard</title>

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
            padding: 22px 30px;
        }

        header h1 {
            margin: 0;
        }

        main {
            padding: 30px;
        }

        .panel {
            background: white;
            max-width: 650px;
            margin: auto;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 3px 12px rgba(0,0,0,0.07);
        }

        .panel h2 {
            margin-top: 0;
        }

        label {
            display: block;
            margin-top: 18px;
            margin-bottom: 7px;
            font-weight: bold;
        }

        input {
            width: 100%;
            padding: 12px;
            border: 1px solid #ccc;
            border-radius: 5px;
            font-size: 15px;
        }

        .botones {
            display: flex;
            gap: 12px;
            margin-top: 25px;
        }

        button, .cancelar {
            padding: 12px 18px;
            border-radius: 5px;
            border: none;
            cursor: pointer;
            text-decoration: none;
            font-weight: bold;
            font-size: 14px;
        }

        button {
            background: #174ea6;
            color: white;
        }

        .cancelar {
            background: #e5e7eb;
            color: #333;
        }

        .mensaje {
            padding: 12px;
            margin: 15px 0;
            border-radius: 5px;
            background: #fce8e6;
            color: #c0392b;
            font-weight: bold;
        }

        @media(max-width: 600px) {
            main {
                padding: 15px;
            }

            .panel {
                padding: 20px;
            }

            .botones {
                flex-direction: column;
            }
        }
    </style>
</head>

<body>

    <header>
        <h1>Dashboard | Editar colaborador</h1>
    </header>

    <main>

        <section class="panel">

            <h2>Modificar información</h2>

            <% if ("campos".equals(error)) { %>
                <div class="mensaje">
                    Todos los campos son obligatorios.
                </div>
            <% } %>

            <% if ("actualizar".equals(error)) { %>
                <div class="mensaje">
                    No fue posible actualizar la información.
                    Verifica que el correo y número de empleado no estén duplicados.
                </div>
            <% } %>

            <form action="<%=request.getContextPath()%>/EditarColaboradorServlet"
                  method="POST">

                <input type="hidden"
                       name="idColaborador"
                       value="<%=colaborador.getIdColaborador()%>">

                <input type="hidden"
                       name="idUsuario"
                       value="<%=colaborador.getIdUsuario()%>">

                <label>Nombre</label>
                <input type="text"
                       name="nombre"
                       value="<%=escapar(colaborador.getNombre())%>"
                       maxlength="100"
                       required>

                <label>Apellido</label>
                <input type="text"
                       name="apellido"
                       value="<%=escapar(colaborador.getApellido())%>"
                       maxlength="100"
                       required>

                <label>Número de empleado</label>
                <input type="text"
                       name="numeroEmpleado"
                       value="<%=escapar(colaborador.getNumeroEmpleado())%>"
                       required>

                <label>Equipo</label>
                <input type="text"
                       name="equipo"
                       value="<%=escapar(colaborador.getEquipo())%>"
                       required>

                <label>Correo electrónico</label>
                <input type="email"
                       name="correo"
                       value="<%=escapar(correo)%>"
                       maxlength="120"
                       required>

                <div class="botones">

                    <button type="submit">
                        Guardar cambios
                    </button>

                    <a class="cancelar"
                       href="<%=request.getContextPath()%>/UsuarioListadoServlet">
                        Cancelar
                    </a>

                </div>

            </form>

        </section>

    </main>

</body>
</html>
