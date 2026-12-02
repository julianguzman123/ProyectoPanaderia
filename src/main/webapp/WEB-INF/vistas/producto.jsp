
<%@page import="java.util.List"%>
<%@page import="com.app.logica.Producto"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Productos - Panadería</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>
<nav>
    <a href="${pageContext.request.contextPath}/index.html">Inicio</a>
    <a href="${pageContext.request.contextPath}/SvProductoListar">Productos</a>
    <a href="${pageContext.request.contextPath}/SvCategoriaListar">Categorías</a>
</nav>
    <h1>Productos de la Panadería</h1>

    <h2>Registrar producto</h2>

    <form action="<%= request.getContextPath() %>/SvProductoCrear" method="POST">

        <label>Nombre:</label>
        <input type="text" name="nombre" required>

        <label>Descripción:</label>
        <input type="text" name="descripcion">

        <label>Precio:</label>
        <input type="number" name="precio" step="0.01" min="0" required>

        <label>Stock:</label>
        <input type="number" name="stock" min="0" required>

        <button type="submit">Guardar producto</button>

    </form>

    <hr>

    <h2>Buscar producto</h2>

    <form action="<%= request.getContextPath() %>/SvProductoBuscar" method="GET">

        <input type="text" name="nombre" placeholder="Nombre del producto">
        <button type="submit">Buscar</button>

    </form>

    <a href="<%= request.getContextPath() %>/SvProductoListar">Mostrar todos</a>

    <hr>

    <h2>Lista de productos</h2>

    <%
        List<Producto> productos = (List<Producto>) request.getAttribute("productos");

        if (productos != null && !productos.isEmpty()) {
    %>

    <table>
        <tr>
            <th>ID</th>
            <th>Nombre</th>
            <th>Descripción</th>
            <th>Precio</th>
            <th>Stock</th>
            <th>Acciones</th>
        </tr>

        <%
            for (Producto producto : productos) {
        %>

        <tr>
            <td><%= producto.getId() %></td>
            <td><%= producto.getNombre() %></td>
            <td><%= producto.getDescripcion() %></td>
            <td><%= producto.getPrecio() %></td>
            <td><%= producto.getStock() %></td>
            <td>
                <a href="<%= request.getContextPath() %>/SvProductoEditar?id=<%= producto.getId() %>">
                    Editar
                </a>

                <form action="<%= request.getContextPath() %>/SvProductoEliminar" method="POST">
                    <input type="hidden" name="id" value="<%= producto.getId() %>">
                    <button type="submit">Eliminar</button>
                </form>
            </td>
        </tr>

        <%
            }
        %>

    </table>

    <%
        } else {
    %>

        <p>No hay productos para mostrar.</p>

    <%
        }
    %>
</html>
