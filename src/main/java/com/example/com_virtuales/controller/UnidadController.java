package com.example.com_virtuales.controller;

import com.example.com_virtuales.model.Unidad;
import com.example.com_virtuales.service.UnidadService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/unidades")
@RequiredArgsConstructor
public class UnidadController {

    private final UnidadService unidadService;

    @GetMapping
    public List<Unidad> listar() {
        return unidadService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Unidad> buscar(@PathVariable Long id) {
        return unidadService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Unidad> crear(@RequestBody Unidad unidad) {
        return ResponseEntity.status(HttpStatus.CREATED).body(unidadService.guardar(unidad));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Unidad> actualizar(@PathVariable Long id, @RequestBody Unidad unidad) {
        unidad.setId(id);
        return ResponseEntity.ok(unidadService.guardar(unidad));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        unidadService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
