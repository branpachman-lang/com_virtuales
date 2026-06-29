package com.example.com_virtuales.controller;

import com.example.com_virtuales.model.Debate;
import com.example.com_virtuales.service.DebateService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/debates")
@RequiredArgsConstructor
public class DebateController {

    private final DebateService debateService;

    @GetMapping
    public List<Debate> listar() {
        return debateService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Debate> buscar(@PathVariable Long id) {
        return debateService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Debate> crear(@RequestBody Debate debate) {
        return ResponseEntity.status(HttpStatus.CREATED).body(debateService.guardar(debate));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Debate> actualizar(@PathVariable Long id, @RequestBody Debate debate) {
        debate.setId(id);
        return ResponseEntity.ok(debateService.guardar(debate));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        debateService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
