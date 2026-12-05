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
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Registrar colaborador | Dashboard</title>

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
            max-width: 850px;
            margin: 35px auto;
            padding: 0 20px;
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

        .formulario {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 20px;
        }

        .campo {
            display: flex;
            flex-direction: column;
        }

        .campo.completo {
            grid-column: 1 / 3;
        }

        label {
            margin-bottom: 8px;
            font-weight: bold;
        }

        input {
            padding: 12px;
            border: 1px solid #ccc;
            border-radius: 6px;
            font-size: 14px;
        }

        .botones {
            grid-column: 1 / 3;
            display: flex;
            gap: 12px;
            margin-top: 10px;
        }

        button, .volver {
            padding: 12px 20px;
            border: none;
            border-radius: 6px;
            text-decoration: none;
            cursor: pointer;
            font-size: 14px;
        }

        button {
            background: #174ea6;
            color: white;
        }

        button:hover {
            background: #123d82;
        }

        .volver {
            background: #e5e7eb;
            color: #333;
        }

        @media(max-width: 600px) {
            .formulario {
                grid-template-columns: 1fr;
            }

            .campo.completo,
            .botones {
                grid-column: 1;
            }
        }
    </style>
</head>

<body>

    <header>
        <h1>Dashboard | Administración</h1>
    </header>

    <main>

        <section class="panel">

            <h2>Registrar colaborador</h2>

            <p class="descripcion">
                Completa los datos para crear una cuenta
                y un perfil de colaborador.
            </p>

            <form class="formulario"
                  action="<%=request.getContextPath()%>/RegistroColaboradorServlet"
                  method="POST">

                <div class="campo">
                    <label for="nombre">Nombre</label>
                    <input type="text"
                           id="nombre"
                           name="nombre"
                           maxlength="100"
                           required>
                </div>

                <div class="campo">
                    <label for="apellido">Apellido</label>
                    <input type="text"
                           id="apellido"
                           name="apellido"
                           maxlength="100"
                           required>
                </div>

                <div class="campo">
                    <label for="numeroEmpleado">Número de empleado</label>
                    <input type="text"
                           id="numeroEmpleado"
                           name="numeroEmpleado"
                           maxlength="50"
                           required>
                </div>

                <div class="campo">
                    <label for="equipo">Equipo</label>
                    <input type="text"
                           id="equipo"
                           name="equipo"
                           maxlength="100"
                           required>
                </div>

                <div class="campo completo">
                    <label for="correo">Correo electrónico</label>
                    <input type="email"
                           id="correo"
                           name="correo"
                           maxlength="120"
                           required>
                </div>

                <div class="campo completo">
                    <label for="contrasena">Contraseña inicial</label>
                    <input type="password"
                           id="contrasena"
                           name="contrasena"
                           minlength="10"
                           required>
                </div>

                <div class="botones">

                    <button type="submit">
                        Registrar colaborador
                    </button>

                    <a class="volver"
                       href="<%=request.getContextPath()%>/admin/usuarios.jsp">
                        Cancelar
                    </a>

                </div>

            </form>

        </section>

    </main>

</body>
</html>
