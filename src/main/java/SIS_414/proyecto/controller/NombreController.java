package SIS_414.proyecto.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class NombreController {

    @GetMapping("/nombre")
    public String mostrarNombreCompleto() {
        return "Diana Coro Llave";
    }

    @PostMapping("/nombre")
    public String recibirNombre(@RequestBody String nombre) {
        return "Hola " + nombre;
    }
}