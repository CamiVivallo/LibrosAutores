<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Detalle del libro</title>
</head>
<body>

    <h1>Detalle del libro</h1>

    <c:choose>

        <c:when test="${libroEncontrado}">
            <p>
                <strong>Nombre del libro:</strong>
                <c:out value="${nombreLibro}" />
            </p>

            <p>
                <strong>Autor:</strong>
                <c:out value="${nombreAutor}" />
            </p>
        </c:when>

        <c:otherwise>
            <p>
                <c:out value="${mensaje}" />
            </p>
        </c:otherwise>

    </c:choose>

    <a href="/libros">
        <button type="button">Volver a la lista de libros</button>
    </a>

</body>
</html>