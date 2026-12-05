
package com.arrayan.ganaderiaarrayan.controller;

import com.arrayan.ganaderiaarrayan.entity.Ganado;
import com.arrayan.ganaderiaarrayan.service.GanadoService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ganado")
@CrossOrigin(origins = "*")
public class GanadoController {

    private final GanadoService ganadoService;

    public GanadoController(GanadoService ganadoService) {
        this.ganadoService = ganadoService;
    }

    // Consultar todos los animales
    @GetMapping
    public ResponseEntity<List<Ganado>> listarTodos() {
        return ResponseEntity.ok(ganadoService.listarTodos());
    }

    // Consultar un animal por ID
    @GetMapping("/{id}")
    public ResponseEntity<Ganado> buscarPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(ganadoService.buscarPorId(id));
    }

    // Registrar un animal
    @PostMapping
    public ResponseEntity<Ganado> guardar(
            @Valid @RequestBody Ganado ganado) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ganadoService.guardar(ganado));
    }

    // Actualizar un animal
    @PutMapping("/{id}")
    public ResponseEntity<Ganado> actualizar(
            @PathVariable Integer id,
            @Valid @RequestBody Ganado ganado) {

        return ResponseEntity.ok(
                ganadoService.actualizar(id, ganado)
        );
    }

    // Eliminar un animal
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        ganadoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
