<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Agregar Plato</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css" />
</head>
<body>
<h1>Agregar Nuevo Plato</h1>
<nav>
    <a href="${pageContext.request.contextPath}/index.jsp">Inicio</a> |
    <a href="${pageContext.request.contextPath}/listPlatos">Lista de Platos</a>
</nav>

<form action="${pageContext.request.contextPath}/addPlato" method="post">
    <label>Nombre:</label>
    <input type="text" name="nombre" required>

    <label>Descripcion:</label>
    <textarea name="descripcion" rows="3" required></textarea>

    <label>Precio:</label>
    <input type="text" name="precio" required>

    <input type="submit" value="Agregar">
</form>
</body>
</html>
