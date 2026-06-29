package com.example.com_virtuales.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.*;

/**
 * Controller MVC encargado de renderizar las vistas del modulo
 * Administrador (Thymeleaf), siguiendo los prototipos de Figma.
 * Los datos mostrados son de ejemplo; deben conectarse a los
 * services reales (ComunidadService, MiembroComService, etc.)
 */
@Controller
@org.springframework.web.bind.annotation.RequestMapping("/admin")
public class AdminViewController {

    @GetMapping("/comunidades")
    public String comunidades(Model model) {
        List<Map<String, Object>> comunidades = new ArrayList<>();
        String[] nombres = {"Quechua", "Aymara", "Asháninka", "Wampis", "Shipibo", "Awajún", "Matsigenka", "Bora"};
        String[] colores = {"#2f6fed", "#1ea672", "#d99a1b", "#6c4fd6", "#e8453c", "#1ea672", "#2f6fed", "#d99a1b"};
        for (int i = 0; i < nombres.length; i++) {
            Map<String, Object> c = new HashMap<>();
            c.put("id", i + 1L);
            c.put("nombre", nombres[i]);
            c.put("color", colores[i % colores.length]);
            c.put("img", "https://picsum.photos/seed/com" + i + "/300/120");
            comunidades.add(c);
        }
        model.addAttribute("comunidades", comunidades);
        model.addAttribute("rolesResumen", List.of(
                Map.of("nombre", "Administrador", "cantidad", 12),
                Map.of("nombre", "Docente", "cantidad", 48),
                Map.of("nombre", "Estudiante", "cantidad", 1188)
        ));
        model.addAttribute("categorias", List.of(
                Map.of("nombre", "Lengua", "cantidad", 8),
                Map.of("nombre", "Tradiciones", "cantidad", 5),
                Map.of("nombre", "Arte", "cantidad", 3)
        ));
        return "admin/comunidades";
    }

    @GetMapping("/comunidades/crear")
    public String crearComunidad(Model model) {
        model.addAttribute("esEdicion", false);
        model.addAttribute("miembrosComunidad", miembrosDemo());
        return "admin/comunidad-form";
    }

    @GetMapping("/comunidades/editar/{id}")
    public String editarComunidad(@PathVariable Long id, Model model) {
        model.addAttribute("esEdicion", true);
        Map<String, Object> comunidad = new HashMap<>();
        comunidad.put("id", id);
        comunidad.put("nombre", "Quechua");
        comunidad.put("descripcion", "Comunidad dedicada a la difusión de la lengua y cultura Quechua.");
        model.addAttribute("comunidad", comunidad);
        model.addAttribute("miembrosComunidad", miembrosDemo());
        return "admin/comunidad-form";
    }

    private List<Map<String, Object>> miembrosDemo() {
        List<Map<String, Object>> lista = new ArrayList<>();
        lista.add(Map.of("nombre", "Juan Perez", "iniciales", "JP", "color", "#2f6fed", "rol", "Docente"));
        lista.add(Map.of("nombre", "Maria Lopez", "iniciales", "ML", "color", "#1ea672", "rol", "Administrador"));
        lista.add(Map.of("nombre", "Luis Torres", "iniciales", "LT", "color", "#d99a1b", "rol", "Moderador"));
        return lista;
    }

    @GetMapping("/miembros")
    public String miembros(Model model) {
        model.addAttribute("stats", Map.of(
                "totalMiembros", "1,248",
                "administradores", 12,
                "gestores", 48,
                "miembros", "1,188"
        ));

        List<Map<String, Object>> miembros = new ArrayList<>();
        miembros.add(Map.of("nombre", "Juan Rodríguez", "correo", "juan.rodriguez@minedu.gob.pe", "iniciales", "JR", "color", "#1ea672", "comunidad", "Quechua", "rol", "Administrador", "estado", "activo", "fechaUnion", "15/03/2024"));
        miembros.add(Map.of("nombre", "Maria López", "correo", "maria.lopez@minedu.gob.pe", "iniciales", "ML", "color", "#2f6fed", "comunidad", "Aymara", "rol", "Docente", "estado", "activo", "fechaUnion", "20/03/2024"));
        miembros.add(Map.of("nombre", "Lucía Antúnez", "correo", "lucia.antunez@minedu.gob.pe", "iniciales", "LA", "color", "#e8453c", "comunidad", "Asháninka", "rol", "Moderador", "estado", "activo", "fechaUnion", "28/03/2024"));
        miembros.add(Map.of("nombre", "Sofía Ríos", "correo", "sofia.rios@minedu.gob.pe", "iniciales", "SR", "color", "#2f6fed", "comunidad", "Wampis", "rol", "Estudiante", "estado", "pendiente", "fechaUnion", "05/04/2024"));
        model.addAttribute("miembros", miembros);
        return "admin/miembros";
    }

    @GetMapping("/mensajes")
    public String mensajes(Model model) {
        List<Map<String, Object>> conversaciones = new ArrayList<>();
        for (int i = 1; i <= 7; i++) {
            conversaciones.add(Map.of(
                    "nombre", "Rosa Perez",
                    "iniciales", "RP",
                    "color", "#e8453c",
                    "ultimoMensaje", "Si sobre el trabajo de Comunicación"
            ));
        }
        model.addAttribute("conversaciones", conversaciones);
        model.addAttribute("docentes", List.of(Map.of("nombre", "Enrique Vega")));
        model.addAttribute("miembrosDisponibles", List.of(
                Map.of("nombre", "Rosa Perez", "iniciales", "RP", "color", "#e8453c"),
                Map.of("nombre", "Rosa Perez", "iniciales", "RP", "color", "#2f6fed")
        ));
        return "admin/mensajes";
    }

    @GetMapping("/notificaciones")
    public String notificaciones(Model model) {
        List<Map<String, Object>> notifs = new ArrayList<>();
        notifs.add(Map.of("id", 1, "titulo", "Solicitud de Acceso a Comunidad Ejemplo 1 Aprobada", "contenido", "Sujeto, Verbo y Predicado.pdf", "leido", false));
        notifs.add(Map.of("id", 2, "titulo", "Nuevo Mensaje", "contenido", "De: Rosa", "leido", false));
        notifs.add(Map.of("id", 3, "titulo", "Nuevo Evento", "contenido", "Nuevo evento publicado en Comunicación", "leido", false));
        for (int i = 4; i <= 9; i++) {
            notifs.add(Map.of("id", i, "titulo", "Solicitud de Acceso a Comunidad Ejemplo 1 Aprobada", "contenido", "Sujeto, Verbo y Predicado.pdf", "leido", true));
        }
        model.addAttribute("notificaciones", notifs);
        return "admin/notificaciones";
    }
}
