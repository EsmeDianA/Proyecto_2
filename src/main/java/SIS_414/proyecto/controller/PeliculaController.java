package SIS_414.proyecto.controller;

import SIS_414.proyecto.model.Pelicula;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class PeliculaController {

    private List<Pelicula> misPeliculas = new ArrayList<>();

    public PeliculaController() {
        misPeliculas.add(new Pelicula("John Wick", "Chad Stahelski", 2014, 101, "Acción", "Un asesino busca venganza."));
        misPeliculas.add(new Pelicula("The Conjuring", "James Wan", 2013, 112, "Terror", "Investigadores paranormales enfrentan un caso oscuro."));
        misPeliculas.add(new Pelicula("Avengers: Endgame", "Anthony Russo", 2019, 181, "Acción", "La batalla final contra Thanos."));
        misPeliculas.add(new Pelicula("Titanic", "James Cameron", 1997, 195, "Romance", "Historia de amor en un barco."));
        misPeliculas.add(new Pelicula("Jurassic Park", "Steven Spielberg", 1993, 127, "Aventura", "Dinosaurios vuelven a la vida."));
        misPeliculas.add(new Pelicula("Fast & Furious 7", "James Wan", 2015, 137, "Acción", "Carreras y acción extrema."));
        misPeliculas.add(new Pelicula("The Dark Knight", "Christopher Nolan", 2008, 152, "Acción", "Batman enfrenta al Joker."));
        misPeliculas.add(new Pelicula("Doctor Strange", "Scott Derrickson", 2016, 115, "Fantasia", "Un cirujano descubre la magia."));
        misPeliculas.add(new Pelicula("Black Panther", "Ryan Coogler", 2018, 134, "Acción", "El rey de Wakanda protege su nación."));
        misPeliculas.add(new Pelicula("Carrie", "Kimberly Peirce", 2013, 100, "Terror", "Una chica con poderes telequinéticos."));

        // 🔥 5 nuevas películas
        misPeliculas.add(new Pelicula("Deadpool", "Tim Miller", 2016, 108, "Acción", "Un antiheroe rompe la cuarta pared."));
        misPeliculas.add(new Pelicula("Joker", "Todd Phillips", 2019, 122, "Drama", "Origen del villano Joker."));
        misPeliculas.add(new Pelicula("Transformers", "Michael Bay", 2007, 144, "Acción", "Robots en guerra en la Tierra."));
        misPeliculas.add(new Pelicula("It", "Andy Muschietti", 2017, 135, "Terror", "Un payaso aterroriza a niños."));
        misPeliculas.add(new Pelicula("Hulk", "Ang Lee", 2003, 138, "Acción", "Un científico se convierte en monstruo."));
    }

    @GetMapping("/peliculas")
    public List<Pelicula> listarPeliculas() {
        return misPeliculas;
    }

    @PostMapping("/peliculas")
    public String agregarPelicula(@RequestBody Pelicula nuevaPelicula) {
        misPeliculas.add(nuevaPelicula);
        return "Película '" + nuevaPelicula.getTitulo() + "' agregada con éxito!";
    }

    @PutMapping("/peliculas/{indice}")
    public String actualizarPelicula(@PathVariable int indice, @RequestBody Pelicula peliculaActualizada) {
        if (indice >= 0 && indice < misPeliculas.size()) {
            misPeliculas.set(indice, peliculaActualizada);
            return "Película en la posición " + indice + " actualizada con éxito.";
        }
        return "Error: Índice fuera de rango.";
    }

    @DeleteMapping("/peliculas/{indice}")
    public String eliminarPelicula(@PathVariable int indice) {
        if (indice >= 0 && indice < misPeliculas.size()) {
            Pelicula eliminada = misPeliculas.remove(indice);
            return "Película '" + eliminada.getTitulo() + "' eliminada correctamente.";
        }
        return "Error: No se pudo encontrar la película para eliminar.";
    }
}