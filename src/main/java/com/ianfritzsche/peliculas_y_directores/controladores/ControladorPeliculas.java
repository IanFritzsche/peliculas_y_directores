package com.ianfritzsche.peliculas_y_directores.controladores;

import org.springframework.web.bind.annotation.*;
import java.util.*;



@RestController
public class ControladorPeliculas {
    
    private static HashMap<String, String> listaPeliculas = new HashMap<String, String>();

    public ControladorPeliculas() {
	listaPeliculas.put("Winnie the Pooh", "Don Hall");	
	listaPeliculas.put("El zorro y el sabueso", "Ted Berman");
	listaPeliculas.put("Tarzán", "Kevin Lima");		
	listaPeliculas.put("Mulán", "Barry Cook");
	listaPeliculas.put("Oliver", "Kevin Lima");	
	listaPeliculas.put("Big Hero 6", "Don Hall");	
    }

    @GetMapping("/peliculas")
    public String obtenerTodasLasPeliculas() {
        StringBuilder sb = new StringBuilder("Lista de películas: ");
        for (Map.Entry<String, String> buscador : listaPeliculas.entrySet()) {
            sb.append("<br>- ").append(buscador.getKey()).append(" [Director: ").append(buscador.getValue()).append("]\n");
        }
        return sb.toString();
    }

    @GetMapping("/peliculas/{nombre}")
    public String obtenerPeliculaPorNombre(@PathVariable String nombre) {
        String director = listaPeliculas.get(nombre);
        if (director != null) {
            return "Película: " + nombre + " | Director: " + director;
        } else {
            return "La película no se encuentra en nuestra lista.";
        }
    }

    @GetMapping("/peliculas/director/{nombre}")
    public String obtenerPeliculasPorDirector(@PathVariable String nombre) {
        List<String> peliculasDelDirector = new ArrayList<>();
        for (Map.Entry<String, String> buscador : listaPeliculas.entrySet()) {
            if (buscador.getValue().equalsIgnoreCase(nombre)) {
                peliculasDelDirector.add(buscador.getKey());
            }
        }

        if (!peliculasDelDirector.isEmpty()) {
            return "Películas dirigidas por " + nombre + ": " + peliculasDelDirector;
        } else {
            return "No contamos con películas con ese director en nuestra lista.";
        }
    }
}
