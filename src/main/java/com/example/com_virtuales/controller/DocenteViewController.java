package com.example.com_virtuales.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.*;

/**
 * Controller MVC encargado de renderizar las vistas del modulo
 * Docente (Publicaciones educativas, Eventos Academicos),
 * siguiendo los prototipos de Figma. Datos de ejemplo: conectar
 * a PublicacionService / EventoService reales cuando esten listos.
 */
@Controller
@RequestMapping("/docente")
public class DocenteViewController {

    @GetMapping("/publicaciones")
    public String publicaciones(Model model) {
        // Listado simple reutilizando el mismo patron de tarjetas
        return "docente/publicacion-form";
    }

    @GetMapping("/publicaciones/crear")
    public String crearPublicacion(Model model) {
        model.addAttribute("esEdicion", false);
        return "docente/publicacion-form";
    }

    @GetMapping("/publicaciones/editar/{id}")
    public String editarPublicacion(@PathVariable Long id, Model model) {
        model.addAttribute("esEdicion", true);
        Map<String, Object> publicacion = new HashMap<>();
        publicacion.put("id", id);
        publicacion.put("titulo", "Material de estudio - Semana 1");
        publicacion.put("contenido", "Contenido descriptivo de ejemplo.");
        model.addAttribute("publicacion", publicacion);
        return "docente/publicacion-form";
    }

    @GetMapping("/eventos")
    public String eventos(Model model) {
        List<Map<String, Object>> eventos = new ArrayList<>();
        String[] titulos = {"Taller de Arte Textil o Cerámica", "Feria de Cuentos y Leyendas", "Seminario de Lenguas Originarias", "Taller de Danza y Música Folclórica"};
        String[] tipos = {"taller", "foro", "seminario", "taller"};
        for (int i = 0; i < titulos.length; i++) {
            Map<String, Object> e = new HashMap<>();
            e.put("id", i + 1L);
            e.put("titulo", titulos[i]);
            e.put("tipo", tipos[i]);
            e.put("imagen", "https://picsum.photos/seed/evt" + i + "/300/120");
            e.put("fecha", "24 de Jun, 2026");
            e.put("hora", "10:00 AM - 02:00 PM");
            e.put("descripcion", "Sesiones guiadas para enseñar técnicas tradicionales y fortalecer la educación intercultural.");
            eventos.add(e);
        }
        model.addAttribute("eventos", eventos);
        return "docente/eventos";
    }

    @GetMapping("/eventos/crear")
    public String crearEvento(Model model) {
        model.addAttribute("esEdicion", false);
        model.addAttribute("eventosProgramados", eventosProgramadosDemo());
        return "docente/evento-form";
    }

    @GetMapping("/eventos/editar/{id}")
    public String editarEvento(@PathVariable Long id, Model model) {
        model.addAttribute("esEdicion", true);
        Map<String, Object> evento = new HashMap<>();
        evento.put("id", id);
        evento.put("titulo", "Taller de Innovación Pedagógica");
        evento.put("descripcion", "Descripción de ejemplo del evento.");
        model.addAttribute("evento", evento);
        model.addAttribute("eventosProgramados", eventosProgramadosDemo());
        return "docente/evento-form";
    }

    private List<Map<String, Object>> eventosProgramadosDemo() {
        List<Map<String, Object>> lista = new ArrayList<>();
        String[] fechas = {"12 Nov", "11 Nov", "08 Nov", "06 Nov"};
        for (String f : fechas) {
            lista.add(Map.of("titulo", "Taller de Innovación Pedagógica", "fechaCorta", f));
        }
        return lista;
    }
}
