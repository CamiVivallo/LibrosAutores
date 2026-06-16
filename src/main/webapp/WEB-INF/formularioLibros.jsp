<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Agregar libro</title>
</head>
<body>

    <h1>Agregar un nuevo libro</h1>

    <form action="/procesa/libro" method="POST">

        <div>
            <label for="nombreLibro">Nombre del libro:</label>

            <input
                type="text"
                id="nombreLibro"
                name="nombreLibro"
                required
            >
        </div>

        <br>

        <div>
            <label for="nombreAutor">Nombre del autor:</label>

            <input
                type="text"
                id="nombreAutor"
                name="nombreAutor"
                required
            >
        </div>

        <br>

        <button type="submit">
            Agregar libro
        </button>

    </form>

    <br>

    <a href="/libros">
        <button type="button">
            Volver a la lista de libros
        </button>
    </a>

</body>
</html>