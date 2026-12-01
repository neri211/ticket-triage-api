package com.neri.tickets.controller;

import com.neri.tickets.dto.TicketDtos.*;
import com.neri.tickets.model.EstadoTicket;
import com.neri.tickets.model.Prioridad;
import com.neri.tickets.service.TicketService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {
    private final TicketService service;

    public TicketController(TicketService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<TicketResponse> crear(@Valid @RequestBody CrearTicketRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(request));
    }

    @GetMapping
    public List<TicketResponse> listar(
        @RequestParam(required = false) EstadoTicket estado,
        @RequestParam(required = false) Prioridad prioridad) {
        return service.listar(estado, prioridad);
    }

    @GetMapping("/{id}")
    public TicketResponse obtener(@PathVariable Long id) { return service.obtener(id); }

    @PutMapping("/{id}")
    public TicketResponse actualizar(@PathVariable Long id, @Valid @RequestBody ActualizarTicketRequest request) {
        return service.actualizar(id, request);
    }

    @PatchMapping("/{id}/estado")
    public TicketResponse cambiarEstado(@PathVariable Long id, @Valid @RequestBody CambiarEstadoRequest request) {
        return service.cambiarEstado(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
