<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Lista de Platos</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css" />
</head>
<body>
<h1>Lista de Platos</h1>
<nav>
    <a href="${pageContext.request.contextPath}/index.jsp">Inicio</a> |
    <a href="${pageContext.request.contextPath}/addPlato.jsp">Agregar Plato</a>
</nav>

<table>
    <thead>
    <tr>
        <th>ID</th>
        <th>Nombre</th>
        <th>Descripcion</th>
        <th>Precio</th>
        <th>Acciones</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="plato" items="${listaPlatos}">
        <tr>
            <td>${plato.id}</td>
            <td>${plato.nombre}</td>
            <td>${plato.descripcion}</td>
            <td>${plato.precio}</td>
            <td>
                <a href="${pageContext.request.contextPath}/editPlato?id=${plato.id}">Editar</a> |
                <a href="${pageContext.request.contextPath}/deletePlato?id=${plato.id}" onclick="return confirm('¿Seguro que quieres eliminar este plato?');">Eliminar</a>

            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>
</body>
</html>
