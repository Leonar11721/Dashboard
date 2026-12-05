<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="java.util.Map"%>
<%@page import="com.dashboard.model.Usuario"%>

<%!
    private String escapar(String texto) {
        if (texto == null) {
            return "-";
        }

        return texto.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
%>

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

    List<Map<String, Object>> usuarios =
            (List<Map<String, Object>>) request.getAttribute("usuarios");

    if (usuarios == null) {
        response.sendRedirect(
                request.getContextPath() + "/UsuarioListadoServlet"
        );
        return;
    }

    String estado = request.getParameter("estado");
    String error = request.getParameter("error");
    String edicion = request.getParameter("edicion");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Usuarios registrados | Dashboard</title>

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
            padding: 25px;
            border-radius: 10px;
            box-shadow: 0 3px 12px rgba(0,0,0,0.07);
        }

        .panel h2 {
            margin-top: 0;
        }

        .tabla-contenedor {
            overflow-x: auto;
            margin-top: 25px;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            min-width: 1100px;
        }

        th, td {
            padding: 14px;
            text-align: left;
            border-bottom: 1px solid #e5e7eb;
        }

        th {
            background: #174ea6;
            color: white;
        }

        tr:hover {
            background: #f7f9fc;
        }

        .activo {
            color: #16803c;
            font-weight: bold;
        }

        .inactivo {
            color: #c0392b;
            font-weight: bold;
        }

        .boton {
            display: inline-block;
            border: none;
            padding: 9px 13px;
            border-radius: 5px;
            color: white;
            cursor: pointer;
            font-weight: bold;
            text-decoration: none;
            font-size: 13px;
        }

        .desactivar {
            background: #c0392b;
        }

        .activar {
            background: #16803c;
        }

        .editar {
            background: #174ea6;
            margin-bottom: 7px;
        }

        .boton:hover {
            opacity: 0.85;
        }

        .sin-accion {
            color: #777;
            font-size: 13px;
        }

        .mensaje {
            padding: 12px;
            margin: 15px 0;
            border-radius: 5px;
            font-weight: bold;
        }

        .exito {
            background: #e5f5e9;
            color: #16803c;
        }

        .advertencia {
            background: #fff3cd;
            color: #856404;
        }

        .error {
            background: #fce8e6;
            color: #c0392b;
        }

        .volver {
            display: inline-block;
            margin-top: 25px;
            color: #174ea6;
            text-decoration: none;
            font-weight: bold;
        }

        .contador {
            color: #666;
        }

        @media(max-width: 600px) {
            main {
                padding: 15px;
            }

            .panel {
                padding: 15px;
            }
        }
    </style>
</head>

<body>

    <header>
        <h1>Dashboard | Usuarios registrados</h1>
    </header>

    <main>

        <section class="panel">

            <h2>Listado de usuarios</h2>

            <p class="contador">
                Total de cuentas registradas:
                <strong><%=usuarios.size()%></strong>
            </p>

            <% if ("actualizado".equals(estado)) { %>
                <div class="mensaje exito">
                    El estado del usuario se actualizó correctamente.
                </div>
            <% } %>

            <% if ("exitoso".equals(edicion)) { %>
                <div class="mensaje exito">
                    Los datos del colaborador se actualizaron correctamente.
                </div>
            <% } %>

            <% if ("propia".equals(error)) { %>
                <div class="mensaje advertencia">
                    No puedes desactivar tu propia cuenta.
                </div>
            <% } %>

            <% if ("actualizar".equals(error)) { %>
                <div class="mensaje error">
                    No fue posible actualizar la información.
                </div>
            <% } %>

            <% if ("datos".equals(error)) { %>
                <div class="mensaje error">
                    Los datos enviados no son válidos.
                </div>
            <% } %>

            <% if ("noencontrado".equals(error)) { %>
                <div class="mensaje error">
                    No se encontró el colaborador solicitado.
                </div>
            <% } %>

            <div class="tabla-contenedor">

                <table>

                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Nombre</th>
                            <th>Correo</th>
                            <th>Rol</th>
                            <th>Número de empleado</th>
                            <th>Equipo</th>
                            <th>Estado</th>
                            <th>Acciones</th>
                        </tr>
                    </thead>

                    <tbody>

                        <% for (Map<String, Object> fila : usuarios) {

                            int idUsuario =
                                    ((Number) fila.get("idUsuario")).intValue();

                            boolean activo =
                                    Boolean.TRUE.equals(fila.get("activo"));

                            boolean esMiCuenta =
                                    idUsuario == usuario.getIdUsuario();

                            String rolFila = (String) fila.get("rol");

                            Object numeroEmpleado =
                                    fila.get("numeroEmpleado");

                            boolean tienePerfil =
                                    numeroEmpleado != null
                                    && !numeroEmpleado.toString().trim().isEmpty();
                        %>

                            <tr>

                                <td><%=idUsuario%></td>

                                <td><%=escapar((String) fila.get("nombre"))%></td>

                                <td><%=escapar((String) fila.get("correo"))%></td>

                                <td><%=escapar(rolFila)%></td>

                                <td><%=escapar((String) fila.get("numeroEmpleado"))%></td>

                                <td><%=escapar((String) fila.get("equipo"))%></td>

                                <td>
                                    <% if (activo) { %>
                                        <span class="activo">Activo</span>
                                    <% } else { %>
                                        <span class="inactivo">Inactivo</span>
                                    <% } %>
                                </td>

                                <td>

                                    <% if (tienePerfil
                                            && "COLABORADOR".equals(rolFila)) { %>

                                        <a class="boton editar"
                                           href="<%=request.getContextPath()%>/EditarColaboradorServlet?id=<%=fila.get("idColaborador")%>">
                                            Editar
                                        </a>

                                    <% } %>

                                    <% if (esMiCuenta) { %>

                                        <div class="sin-accion">
                                            Cuenta actual
                                        </div>

                                    <% } else { %>

                                        <form action="<%=request.getContextPath()%>/CambiarEstadoUsuarioServlet"
                                              method="POST"
                                              onsubmit="return confirm('¿Estás seguro de cambiar el estado de esta cuenta?');">

                                            <input type="hidden"
                                                   name="idUsuario"
                                                   value="<%=idUsuario%>">

                                            <input type="hidden"
                                                   name="activo"
                                                   value="<%=!activo%>">

                                            <% if (activo) { %>

                                                <button type="submit"
                                                        class="boton desactivar">
                                                    Desactivar
                                                </button>

                                            <% } else { %>

                                                <button type="submit"
                                                        class="boton activar">
                                                    Activar
                                                </button>

                                            <% } %>

                                        </form>

                                    <% } %>

                                </td>

                            </tr>

                        <% } %>

                        <% if (usuarios.isEmpty()) { %>
                            <tr>
                                <td colspan="8">
                                    No hay usuarios registrados.
                                </td>
                            </tr>
                        <% } %>

                    </tbody>

                </table>

            </div>

            <a class="volver"
               href="<%=request.getContextPath()%>/admin/usuarios.jsp">
                ← Volver a administración
            </a>

        </section>

    </main>

</body>
</html>
