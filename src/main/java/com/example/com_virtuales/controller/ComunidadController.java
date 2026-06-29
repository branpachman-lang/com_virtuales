package com.example.com_virtuales.controller;

import com.example.com_virtuales.model.Comunidad;
import com.example.com_virtuales.service.ComunidadService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comunidades")
@RequiredArgsConstructor
public class ComunidadController {

    private final ComunidadService comunidadService;

    @GetMapping
    public List<Comunidad> listar() {
        return comunidadService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Comunidad> buscar(@PathVariable Long id) {
        return comunidadService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Comunidad> crear(@RequestBody Comunidad comunidad) {
        return ResponseEntity.status(HttpStatus.CREATED).body(comunidadService.guardar(comunidad));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Comunidad> actualizar(@PathVariable Long id, @RequestBody Comunidad comunidad) {
        comunidad.setId(id);
        return ResponseEntity.ok(comunidadService.guardar(comunidad));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        comunidadService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
