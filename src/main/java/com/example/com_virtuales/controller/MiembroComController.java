package com.example.com_virtuales.controller;

import com.example.com_virtuales.model.MiembroCom;
import com.example.com_virtuales.service.MiembroComService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/miembros")
@RequiredArgsConstructor
public class MiembroComController {

    private final MiembroComService miembroComService;

    @GetMapping
    public List<MiembroCom> listar() {
        return miembroComService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<MiembroCom> buscar(@PathVariable Long id) {
        return miembroComService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<MiembroCom> crear(@RequestBody MiembroCom miembroCom) {
        return ResponseEntity.status(HttpStatus.CREATED).body(miembroComService.guardar(miembroCom));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MiembroCom> actualizar(@PathVariable Long id, @RequestBody MiembroCom miembroCom) {
        miembroCom.setId(id);
        return ResponseEntity.ok(miembroComService.guardar(miembroCom));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        miembroComService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
