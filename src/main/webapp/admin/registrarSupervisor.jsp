<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    HttpSession sesion = request.getSession(false);

    if (sesion == null ||
        !"ADMINISTRADOR".equals(sesion.getAttribute("rol"))) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    String error = request.getParameter("error");
%>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Registrar supervisor</title>

    <style>
        * {
            box-sizing: border-box;
        }

        body {
            margin: 0;
            padding: 30px 15px;
            font-family: Arial, sans-serif;
            background: #f4f6f9;
        }

        .contenedor {
            max-width: 500px;
            margin: 40px auto;
            padding: 30px;
            background: white;
            border-radius: 10px;
            box-shadow: 0 3px 12px rgba(0,0,0,.08);
        }

        h2 {
            margin-top: 0;
            color: #222;
        }

        p {
            color: #666;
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
            border-radius: 6px;
            font-size: 15px;
        }

        button, .volver {
            display: inline-block;
            margin-top: 22px;
            padding: 12px 18px;
            border: none;
            border-radius: 6px;
            text-decoration: none;
            font-size: 15px;
            cursor: pointer;
        }

        button {
            background: #172b4d;
            color: white;
        }

        .volver {
            background: #e9edf2;
            color: #222;
        }

        .error {
            padding: 12px;
            background: #ffe5e5;
            color: #a00000;
            border-radius: 6px;
        }
    </style>
</head>

<body>

<div class="contenedor">

    <h2>Registrar supervisor</h2>
    <p>Completa los datos para crear una cuenta de supervisor.</p>

    <% if ("datos".equals(error)) { %>
        <div class="error">
            Verifica que todos los campos estén completos y que la
            contraseña tenga al menos 10 caracteres.
        </div>
    <% } else if ("registro".equals(error)) { %>
        <div class="error">
            No fue posible registrar al supervisor.
            Verifica que el correo no esté registrado.
        </div>
    <% } %>

    <form action="<%=request.getContextPath()%>/RegistroSupervisorServlet"
          method="POST">

        <label>Nombre completo</label>
        <input type="text" name="nombre" required maxlength="100">

        <label>Correo electrónico</label>
        <input type="email" name="correo" required maxlength="120">

        <label>Contraseña</label>
        <input type="password" name="contrasena"
               required minlength="10">

        <button type="submit">Registrar supervisor</button>

    </form>

    <a class="volver"
       href="<%=request.getContextPath()%>/admin/usuarios.jsp">
        Volver
    </a>

</div>

</body>
</html>
