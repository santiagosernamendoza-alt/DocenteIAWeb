<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="com.docenteia.modelo.Area"%>
<%!
    // Evita que el texto escrito por el usuario se interprete como HTML
    private String esc(String texto) {
        if (texto == null) {
            return "";
        }
        return texto.replace("&", "&amp;").replace("<", "&lt;")
                .replace(">", "&gt;").replace("\"", "&quot;");
    }
%>
<%
    List<Area> areas = (List<Area>) request.getAttribute("areas");
    Area areaEditar = (Area) request.getAttribute("areaEditar");
    String mensaje = (String) request.getAttribute("mensaje");
    String error = (String) request.getAttribute("error");
    boolean editando = areaEditar != null;
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Docente IA - Áreas</title>
    <style>
        body { font-family: Arial, sans-serif; background: #F3F5F9; margin: 0; color: #172033; }
        header { background: #3451D1; color: #fff; padding: 18px 32px; }
        main { max-width: 980px; margin: 24px auto; padding: 0 16px; }
        .card { background: #fff; border-radius: 10px; padding: 20px; margin-bottom: 20px;
                box-shadow: 0 1px 4px rgba(0,0,0,.08); }
        label { display: block; font-weight: bold; margin: 10px 0 4px; }
        input, textarea { width: 100%; padding: 8px; border: 1px solid #C9D0DC; border-radius: 6px;
                          box-sizing: border-box; font-size: 15px; }
        button, .btn { background: #3451D1; color: #fff; border: 0; padding: 9px 16px;
                       border-radius: 6px; cursor: pointer; text-decoration: none; font-size: 14px; }
        .btn.gris { background: #5E6A7E; }
        .btn.rojo { background: #C93636; }
        table { width: 100%; border-collapse: collapse; }
        th, td { text-align: left; padding: 10px; border-bottom: 1px solid #E1E6EE; }
        th { background: #E8EDFB; }
        .ok { background: #E3F6EE; color: #0B6B52; padding: 10px; border-radius: 6px; }
        .error { background: #FDECEC; color: #A12626; padding: 10px; border-radius: 6px; }
    </style>
</head>
<body>
<header>
    <h1 style="margin:0">Docente IA</h1>
    <div>Gestión de áreas o asignaturas</div>
</header>
<main>
    <% if (mensaje != null) { %>
        <p class="ok"><%= esc(mensaje) %></p>
    <% } %>
    <% if (error != null) { %>
        <p class="error"><%= esc(error) %></p>
    <% } %>

    <div class="card">
        <h2><%= editando ? "Editar área" : "Nueva área" %></h2>
        <form action="areas" method="post">
            <input type="hidden" name="idArea" value="<%= editando ? areaEditar.getIdArea() : "" %>">
            <label for="nombre">Nombre del área *</label>
            <input type="text" id="nombre" name="nombre" maxlength="80" required
                   value="<%= editando ? esc(areaEditar.getNombre()) : "" %>">
            <label for="descripcion">Descripción</label>
            <textarea id="descripcion" name="descripcion" rows="3" maxlength="255"><%= editando ? esc(areaEditar.getDescripcion()) : "" %></textarea>
            <p>
                <button type="submit"><%= editando ? "Actualizar" : "Guardar" %></button>
                <% if (editando) { %>
                    <a class="btn gris" href="areas">Cancelar</a>
                <% } %>
            </p>
        </form>
    </div>

    <div class="card">
        <h2>Áreas registradas</h2>
        <table>
            <tr><th>ID</th><th>Nombre</th><th>Descripción</th><th>Acciones</th></tr>
            <% if (areas != null) {
                   for (Area area : areas) { %>
            <tr>
                <td><%= area.getIdArea() %></td>
                <td><%= esc(area.getNombre()) %></td>
                <td><%= esc(area.getDescripcion()) %></td>
                <td>
                    <a class="btn gris" href="areas?accion=editar&id=<%= area.getIdArea() %>">Editar</a>
                    <a class="btn rojo" href="areas?accion=eliminar&id=<%= area.getIdArea() %>"
                       onclick="return confirm('¿Eliminar esta área?');">Eliminar</a>
                </td>
            </tr>
            <%     }
               } %>
        </table>
    </div>
</main>
</body>
</html>