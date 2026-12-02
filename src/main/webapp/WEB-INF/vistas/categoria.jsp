
<%@page import="java.util.List"%>
<%@page import="com.app.logica.Categoria"%>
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
    <header>
        <h1>Categorías de la Panadería</h1>
    </header>

    <div class="contenido">

        <h2>Registrar categoría</h2>

        <form action="<%= request.getContextPath() %>/SvCategoriaCrear" method="POST">

            <label>Nombre:</label>
            <input type="text" name="nombre" required>

            <label>Descripción:</label>
            <input type="text" name="descripcion">

            <button type="submit">Guardar categoría</button>

        </form>

        <h2>Buscar categoría</h2>

        <form action="<%= request.getContextPath() %>/SvCategoriaBuscar" method="GET">

            <input type="text" name="nombre" placeholder="Nombre de la categoría">

            <button type="submit">Buscar</button>

        </form>

        <a href="<%= request.getContextPath() %>/SvCategoriaListar">
            Mostrar todas las categorías
        </a>

        <h2>Lista de categorías</h2>

        <%
            List<Categoria> categorias =
                (List<Categoria>) request.getAttribute("categorias");

            if (categorias != null && !categorias.isEmpty()) {
        %>

        <table border="1" align="center">

            <tr>
                <th>ID</th>
                <th>Nombre</th>
                <th>Descripción</th>
                <th>Acciones</th>
            </tr>

            <%
                for (Categoria categoria : categorias) {
            %>

            <tr>
                <td><%= categoria.getId() %></td>
                <td><%= categoria.getNombre() %></td>
                <td><%= categoria.getDescripcion() %></td>

                <td>

                    <a href="<%= request.getContextPath() %>/SvCategoriaEditar?id=<%= categoria.getId() %>">
                        Editar
                    </a>

                    <form action="<%= request.getContextPath() %>/SvCategoriaEliminar" method="POST">

                        <input type="hidden" name="id" value="<%= categoria.getId() %>">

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

            <p>No hay categorías registradas.</p>

        <%
            }
        %>

    <footer>
        <p>Panadería - Todos los derechos reservados</p>
    </footer>

</body>
</html>
