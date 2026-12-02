
<%@page import="com.app.logica.Categoria"%>
<%
    Categoria categoria = (Categoria) request.getAttribute("categoria");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Editar categoría</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/css/estilos.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/css/formulario.css">
</head>
<body>

    <h1>Editar categoría</h1>

    <form action="<%=request.getContextPath()%>/SvCategoriaEditar" method="POST">

        <input type="hidden" name="id" value="<%=categoria.getId()%>">

        <label>Nombre:</label>
        <input type="text" name="nombre" value="<%=categoria.getNombre()%>" required>

        <label>Descripción:</label>
        <input type="text" name="descripcion" value="<%=categoria.getDescripcion()%>">

        <button type="submit">Guardar cambios</button>

    </form>

    <a href="<%=request.getContextPath()%>/SvCategoriaListar">Volver a categorías</a>

</body>
</html>
