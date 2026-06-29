package com.example.com_virtuales.controller;

import com.example.com_virtuales.model.Mensaje;
import com.example.com_virtuales.service.MensajeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mensajes")
@RequiredArgsConstructor
public class MensajeController {

    private final MensajeService mensajeService;

    @GetMapping
    public List<Mensaje> listar() {
        return mensajeService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Mensaje> buscar(@PathVariable Long id) {
        return mensajeService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Mensaje> crear(@RequestBody Mensaje mensaje) {
        return ResponseEntity.status(HttpStatus.CREATED).body(mensajeService.guardar(mensaje));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Mensaje> actualizar(@PathVariable Long id, @RequestBody Mensaje mensaje) {
        mensaje.setId(id);
        return ResponseEntity.ok(mensajeService.guardar(mensaje));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        mensajeService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
