package com.barberia.reservas.controller;

import com.barberia.reservas.model.Barbero;
import com.barberia.reservas.repository.BarberoRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/barberos")
@Tag(name = "Barberos", description = "Operaciones sobre los barberos de la barbería")
public class BarberoController {

    @Autowired
    private BarberoRepository barberoRepository;

    @Operation(summary = "Listar todos los barberos")
    @GetMapping
    public List<Barbero> listarBarberos() {
        return barberoRepository.findAll();
    }

    @Operation(summary = "Registrar un nuevo barbero")
    @PostMapping
    public Barbero crearBarbero(@Valid @RequestBody Barbero barbero) {
        return barberoRepository.save(barbero);
    }

    @Operation(summary = "Obtener un barbero por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Barbero> obtenerBarberoPorId(@PathVariable Long id) {
        return barberoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Eliminar un barbero")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarBarbero(@PathVariable Long id) {
        if (barberoRepository.existsById(id)) {
            barberoRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
