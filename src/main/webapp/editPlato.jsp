<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Editar Plato</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css" />
</head>
<body>
<h1>Editar Plato</h1>
<form action="${pageContext.request.contextPath}/editPlato" method="post">
    <input type="hidden" name="id" value="${plato.id}" />

    <label for="nombre">Nombre:</label>
    <input type="text" id="nombre" name="nombre" value="${plato.nombre}" required />
    <br>

    <label for="descripcion">Descripcion:</label>
    <input type="text" id="descripcion" name="descripcion" value="${plato.descripcion}" required />
    <br>

    <label for="precio">Precio:</label>
    <input type="number" step="0.01" id="precio" name="precio" value="${plato.precio}" required />
    <br>

    <input type="submit" value="Guardar Cambios" />
</form>

<br>
<a href="${pageContext.request.contextPath}/listPlatos">Volver a la lista</a>
</body>
</html>
