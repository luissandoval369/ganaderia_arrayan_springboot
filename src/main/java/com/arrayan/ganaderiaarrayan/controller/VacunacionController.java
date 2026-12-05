
package com.arrayan.ganaderiaarrayan.controller;

import com.arrayan.ganaderiaarrayan.entity.Vacunacion;
import com.arrayan.ganaderiaarrayan.service.VacunacionService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vacunaciones")
@CrossOrigin(origins = "*")
public class VacunacionController {

    private final VacunacionService vacunacionService;

    public VacunacionController(VacunacionService vacunacionService) {
        this.vacunacionService = vacunacionService;
    }

    // Consultar todas las vacunaciones
    @GetMapping
    public ResponseEntity<List<Vacunacion>> listarTodas() {
        return ResponseEntity.ok(vacunacionService.listarTodas());
    }

    // Consultar vacunación por ID
    @GetMapping("/{id}")
    public ResponseEntity<Vacunacion> buscarPorId(
            @PathVariable Integer id) {
        return ResponseEntity.ok(vacunacionService.buscarPorId(id));
    }

    // Registrar vacunación
    @PostMapping
    public ResponseEntity<Vacunacion> guardar(
            @Valid @RequestBody Vacunacion vacunacion) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(vacunacionService.guardar(vacunacion));
    }

    // Actualizar vacunación
    @PutMapping("/{id}")
    public ResponseEntity<Vacunacion> actualizar(
            @PathVariable Integer id,
            @Valid @RequestBody Vacunacion vacunacion) {
        return ResponseEntity.ok(
                vacunacionService.actualizar(id, vacunacion)
        );
    }

    // Eliminar vacunación
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        vacunacionService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
