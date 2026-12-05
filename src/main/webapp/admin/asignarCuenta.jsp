<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="com.dashboard.model.Usuario"%>
<%@page import="com.dashboard.model.Colaborador"%>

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

    List<Colaborador> colaboradores =
            (List<Colaborador>) request.getAttribute("colaboradores");

    if (colaboradores == null) {
        response.sendRedirect(
            request.getContextPath() + "/ListarColaboradoresSinCuentaServlet");
        return;
    }

    String error = request.getParameter("error");
%>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Asignar cuenta | Dashboard</title>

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

        main {
            max-width: 750px;
            margin: 35px auto;
            padding: 0 20px;
        }

        .panel {
            background: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 3px 12px rgba(0,0,0,.07);
        }

        h2 {
            margin-top: 0;
            color: #222;
        }

        .descripcion {
            color: #666;
            margin-bottom: 25px;
        }

        label {
            display: block;
            margin: 18px 0 8px;
            font-weight: bold;
        }

        input, select {
            width: 100%;
            padding: 12px;
            border: 1px solid #ccc;
            border-radius: 6px;
            font-size: 15px;
        }

        button, .volver {
            display: inline-block;
            margin-top: 22px;
            padding: 12px 20px;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            text-decoration: none;
            font-size: 14px;
        }

        button {
            background: #174ea6;
            color: white;
        }

        .volver {
            background: #e5e7eb;
            color: #333;
            margin-left: 8px;
        }

        .error {
            padding: 12px;
            background: #ffe5e5;
            color: #a00000;
            border-radius: 6px;
            margin-bottom: 15px;
        }

        .aviso {
            padding: 12px;
            background: #eaf2ff;
            color: #174ea6;
            border-radius: 6px;
            margin-bottom: 20px;
        }
    </style>
</head>

<body>

<header>
    <h1>Dashboard | Administración</h1>
</header>

<main>

    <section class="panel">

        <h2>Asignar cuenta a colaborador</h2>

        <p class="descripcion">
            Selecciona un colaborador existente para crearle
            una cuenta de acceso al sistema.
        </p>

        <div class="aviso">
            Esta operación conserva el perfil y los resultados
            de desempeño existentes.
        </div>

        <% if ("datos".equals(error)) { %>
            <div class="error">
                Verifica que todos los campos estén completos
                y que la contraseña tenga al menos 10 caracteres.
            </div>
        <% } else if ("registro".equals(error)) { %>
            <div class="error">
                No fue posible asignar la cuenta.
                Verifica que el correo no esté registrado
                y que el colaborador no tenga otra cuenta.
            </div>
        <% } %>

        <% if (colaboradores.isEmpty()) { %>

            <p>No hay colaboradores disponibles sin cuenta.</p>

        <% } else { %>

            <form action="<%=request.getContextPath()%>/AsignarCuentaColaboradorServlet"
                  method="POST">

                <label for="idColaborador">Colaborador</label>

                <select id="idColaborador"
                        name="idColaborador"
                        required>

                    <option value="">Selecciona un colaborador</option>

                    <% for (Colaborador c : colaboradores) { %>

                        <option value="<%=c.getIdColaborador()%>">
                            <%=c.getNombre()%> <%=c.getApellido()%>
                            - <%=c.getNumeroEmpleado()%>
                        </option>

                    <% } %>

                </select>

                <label for="correo">Correo electrónico</label>

                <input type="email"
                       id="correo"
                       name="correo"
                       maxlength="120"
                       required>

                <label for="contrasena">Contraseña inicial</label>

                <input type="password"
                       id="contrasena"
                       name="contrasena"
                       minlength="10"
                       required>

                <button type="submit">
                    Asignar cuenta
                </button>

                <a class="volver"
                   href="<%=request.getContextPath()%>/admin/usuarios.jsp">
                    Cancelar
                </a>

            </form>

        <% } %>

    </section>

</main>

</body>
</html>
