<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Libros y Autores</title>
</head>
<body>

    <h1>Lista de libros</h1>

    <ul>
        <c:forEach var="libro" items="${listaLibros}">
            <li>
                <a href="/libros/${libro.key}">
                    <c:out value="${libro.key}" />
                </a>
            </li>
        </c:forEach>
    </ul>

    <a href="/libros/formulario">
        Agregar un nuevo libro
    </a>

</body>
</html>