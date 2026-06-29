package com.example.com_virtuales.controller;

import com.example.com_virtuales.model.SolicitudIngreso;
import com.example.com_virtuales.service.SolicitudIngresoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/solicitudes")
@RequiredArgsConstructor
public class SolicitudIngresoController {

    private final SolicitudIngresoService solicitudService;

    @GetMapping
    public List<SolicitudIngreso> listar() {
        return solicitudService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<SolicitudIngreso> buscar(@PathVariable Long id) {
        return solicitudService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<SolicitudIngreso> crear(@RequestBody SolicitudIngreso solicitud) {
        return ResponseEntity.status(HttpStatus.CREATED).body(solicitudService.guardar(solicitud));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SolicitudIngreso> actualizar(@PathVariable Long id, @RequestBody SolicitudIngreso solicitud) {
        solicitud.setId(id);
        return ResponseEntity.ok(solicitudService.guardar(solicitud));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        solicitudService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
