
<%@page import="com.app.logica.Producto"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Editar Producto - Panadería</title>

    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/estilos.css">
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/formulario.css">
</head>

<body>

    <header>
        <h1>Editar Producto</h1>
    </header>

    <div class="contenido">

        <%
            Producto producto = (Producto) request.getAttribute("producto");
        %>

        <form action="<%= request.getContextPath() %>/SvProductoEditar" method="POST">

            <input type="hidden" name="id" value="<%= producto.getId() %>">

            <label>Nombre:</label>
            <input type="text" name="nombre" value="<%= producto.getNombre() %>" required>

            <label>Descripción:</label>
            <input type="text" name="descripcion" value="<%= producto.getDescripcion() %>">

            <label>Precio:</label>
            <input type="number" name="precio" step="0.01" value="<%= producto.getPrecio() %>" required>

            <label>Stock:</label>
            <input type="number" name="stock" value="<%= producto.getStock() %>" required>

            <button type="submit">Guardar cambios</button>

        </form>

        <a href="<%= request.getContextPath() %>/SvProductoListar">
            Volver a productos
        </a>

    </div>

    <footer>
        <p>Panadería - Todos los derechos reservados</p>
    </footer>

</body>
</html>
