package com.barberia.reservas.controller;

import com.barberia.reservas.model.Reserva;
import com.barberia.reservas.repository.BarberoRepository;
import com.barberia.reservas.repository.ClienteRepository;
import com.barberia.reservas.repository.ReservaRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservas")
@Tag(name = "Reservas", description = "Operaciones de gestión de citas y reservas en la barbería")
public class ReservaController {

    @Autowired
    private ReservaRepository reservaRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private BarberoRepository barberoRepository;

    @Operation(summary = "Listar todas las reservas")
    @GetMapping
    public List<Reserva> listarReservas() {
        return reservaRepository.findAll();
    }

    @Operation(summary = "Crear una nueva reserva")
    @PostMapping
    public ResponseEntity<Reserva> crearReserva(@Valid @RequestBody Reserva reserva) {
        // Validar que el cliente exista
        if (reserva.getCliente() == null || reserva.getCliente().getId() == null ||
                !clienteRepository.existsById(reserva.getCliente().getId())) {
            return ResponseEntity.badRequest().build();
        }

        // Validar que el barbero exista
        if (reserva.getBarbero() == null || reserva.getBarbero().getId() == null ||
                !barberoRepository.existsById(reserva.getBarbero().getId())) {
            return ResponseEntity.badRequest().build();
        }

        // Estado inicial por defecto si no viene especificado
        if (reserva.getEstado() == null || reserva.getEstado().isEmpty()) {
            reserva.setEstado("PENDIENTE");
        }

        Reserva nuevaReserva = reservaRepository.save(reserva);
        return ResponseEntity.ok(nuevaReserva);
    }

    @Operation(summary = "Obtener una reserva por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Reserva> obtenerReservaPorId(@PathVariable Long id) {
        return reservaRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Cancelar o actualizar el estado de una reserva")
    @PutMapping("/{id}/estado")
    public ResponseEntity<Reserva> actualizarEstadoReserva(@PathVariable Long id, @RequestParam String estado) {
        return reservaRepository.findById(id).map(reserva -> {
            reserva.setEstado(estado);
            Reserva actualizada = reservaRepository.save(reserva);
            return ResponseEntity.ok(actualizada);
        }).orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Eliminar una reserva")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarReserva(@PathVariable Long id) {
        if (reservaRepository.existsById(id)) {
            reservaRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
