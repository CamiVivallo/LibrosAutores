package com.cami.controladores;

import java.util.HashMap;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ControladorLibros {

    // HashMap:
    // clave = nombre del libro
    // valor = nombre del autor
    private static HashMap<String, String> listaLibros = new HashMap<String, String>();

    // Constructor que agrega información inicial de prueba
    public ControladorLibros() {

        listaLibros.put("Odisea", "Homero");
        listaLibros.put(
                "Don Quijote de la Mancha",
                "Miguel de Cervantes");
        listaLibros.put(
                "El Código Da Vinci",
                "Dan Brown");
        listaLibros.put(
                "Alicia en el país de las maravillas",
                "Lewis Carroll");
        listaLibros.put(
                "El Hobbit",
                "J.R.R. Tolkien");
        listaLibros.put(
                "El alquimista",
                "Paulo Coelho");
    }

    // Muestra todos los libros
    @GetMapping("/libros")
    public String obtenerTodosLosLibros(Model model) {

        model.addAttribute("listaLibros", listaLibros);

        return "libros";
    }

    // Muestra la información de un libro específico
    @GetMapping("/libros/{nombre}")
    public String obtenerInformacionDeLibro(
            @PathVariable("nombre") String nombre,
            Model model) {

        if (listaLibros.containsKey(nombre)) {

            String autor = listaLibros.get(nombre);

            model.addAttribute("nombreLibro", nombre);
            model.addAttribute("nombreAutor", autor);
            model.addAttribute("libroEncontrado", true);

        } else {

            model.addAttribute(
                    "mensaje",
                    "El libro no se encuentra en nuestra lista.");

            model.addAttribute("libroEncontrado", false);
        }

        return "detalleLibro";
    }

    // Muestra el formulario para agregar un libro
    @GetMapping("/libros/formulario")
    public String formularioLibro() {

        return "formularioLibros";
    }

    // Recibe y procesa los datos enviados por el formulario
    @PostMapping("/procesa/libro")
    public String procesaLibro(
            @RequestParam("nombreLibro") String nombreLibro,
            @RequestParam("nombreAutor") String nombreAutor) {

        // Agrega el nuevo libro y su autor al HashMap
        listaLibros.put(nombreLibro, nombreAutor);

        // Redirecciona a la lista actualizada
        return "redirect:/libros";
    }
}
