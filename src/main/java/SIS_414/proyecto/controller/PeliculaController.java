package SIS_414.proyecto.controller;

import SIS_414.proyecto.model.Pelicula;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class PeliculaController {

    private final List<Pelicula> listaPeliculas = new ArrayList<>(Arrays.asList(
        new Pelicula("Oppenheimer", "Christopher Nolan", 2023, 180, "Drama", "Historia del creador de la bomba atómica."),
        new Pelicula("Dune", "Denis Villeneuve", 2021, 155, "Ciencia Ficcion", "Un joven lucha por su destino en un planeta desértico."),
        new Pelicula("The Batman", "Matt Reeves", 2022, 176, "Accion", "Batman enfrenta al Acertijo en Gotham."),
        new Pelicula("Avengers: Endgame", "Anthony Russo", 2019, 181, "Accion", "Los héroes intentan revertir el daño de Thanos."),
        new Pelicula("Get Out", "Jordan Peele", 2017, 104, "Terror", "Un joven descubre un oscuro secreto familiar."),
        new Pelicula("A Quiet Place", "John Krasinski", 2018, 90, "Terror", "Una familia vive en silencio para sobrevivir."),
        new Pelicula("The Notebook", "Nick Cassavetes", 2004, 123, "Romance", "Una historia de amor que supera el tiempo."),
        new Pelicula("Whiplash", "Damien Chazelle", 2014, 106, "Drama", "Un joven baterista busca la perfección."),
        new Pelicula("Mad Max: Fury Road", "George Miller", 2015, 120, "Accion", "Una persecución en un mundo postapocalíptico."),
        new Pelicula("The Shawshank Redemption", "Frank Darabont", 1994, 142, "Drama", "Historia de esperanza dentro de una prisión."),
        new Pelicula("Parasite", "Bong Joon-ho", 2019, 132, "Drama", "Una familia pobre se infiltra en una rica."),
        new Pelicula("Joker", "Todd Phillips", 2019, 122, "Drama", "Origen del famoso villano de Gotham."),
        new Pelicula("Frozen", "Chris Buck", 2013, 102, "Animacion", "Una princesa con poderes de hielo."),
        new Pelicula("Spider-Man: No Way Home", "Jon Watts", 2021, 148, "Accion", "Multiverso y versiones de Spider-Man."),
        new Pelicula("Coco", "Lee Unkrich", 2017, 105, "Animacion", "Un niño viaja al mundo de los muertos.")
    ));

    @GetMapping("/peliculas")
    public List<Pelicula> obtenerPeliculas(
        @RequestParam(name = "anio", required = false) Integer anio,
        @RequestParam(name = "genero", required = false) String genero,
        @RequestParam(name = "titulo", required = false) String titulo) {

        return listaPeliculas.stream()
            .filter(p -> (anio == null || p.getAnio() == anio))
            .filter(p -> (genero == null || p.getGenero().equalsIgnoreCase(genero)))
            .filter(p -> (titulo == null || p.getTitulo().toLowerCase().contains(titulo.toLowerCase())))
            .collect(Collectors.toList());
    }

    @PostMapping("/peliculas")
    public Pelicula agregarPelicula(@RequestBody Pelicula nuevaPelicula) {
        listaPeliculas.add(nuevaPelicula);
        return nuevaPelicula;
    }
}