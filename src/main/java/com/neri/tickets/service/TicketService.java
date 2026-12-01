package com.neri.tickets.service;

import com.neri.tickets.dto.TicketDtos.*;
import com.neri.tickets.exception.TicketNoEncontradoException;
import com.neri.tickets.model.EstadoTicket;
import com.neri.tickets.model.Prioridad;
import com.neri.tickets.model.Ticket;
import com.neri.tickets.repository.TicketRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class TicketService {
    private final TicketRepository repository;

    public TicketService(TicketRepository repository) {
        this.repository = repository;
    }

    public TicketResponse crear(CrearTicketRequest request) {
        Ticket ticket = new Ticket(request.titulo().trim(), request.descripcion().trim(), request.prioridad());
        return respuesta(repository.save(ticket));
    }

    @Transactional(readOnly = true)
    public List<TicketResponse> listar(EstadoTicket estado, Prioridad prioridad) {
        return repository.findAll().stream()
            .filter(ticket -> estado == null || ticket.getEstado() == estado)
            .filter(ticket -> prioridad == null || ticket.getPrioridad() == prioridad)
            .sorted((a, b) -> b.getCreadoEn().compareTo(a.getCreadoEn()))
            .map(this::respuesta)
            .toList();
    }

    @Transactional(readOnly = true)
    public TicketResponse obtener(Long id) {
        return respuesta(buscar(id));
    }

    public TicketResponse actualizar(Long id, ActualizarTicketRequest request) {
        Ticket ticket = buscar(id);
        ticket.setTitulo(request.titulo().trim());
        ticket.setDescripcion(request.descripcion().trim());
        ticket.setPrioridad(request.prioridad());
        return respuesta(repository.save(ticket));
    }

    public TicketResponse cambiarEstado(Long id, CambiarEstadoRequest request) {
        Ticket ticket = buscar(id);
        ticket.setEstado(request.estado());
        return respuesta(repository.save(ticket));
    }

    public void eliminar(Long id) {
        repository.delete(buscar(id));
    }

    @Transactional(readOnly = true)
    public ResumenResponse resumen() {
        List<Ticket> tickets = repository.findAll();
        long abiertos = tickets.stream().filter(t -> t.getEstado() == EstadoTicket.ABIERTO).count();
        long progreso = tickets.stream().filter(t -> t.getEstado() == EstadoTicket.EN_PROGRESO).count();
        long resueltos = tickets.stream().filter(t -> t.getEstado() == EstadoTicket.RESUELTO).count();
        return new ResumenResponse(tickets.size(), abiertos, progreso, resueltos);
    }

    private Ticket buscar(Long id) {
        return repository.findById(id).orElseThrow(() -> new TicketNoEncontradoException(id));
    }

    private TicketResponse respuesta(Ticket ticket) {
        return new TicketResponse(ticket.getId(), ticket.getTitulo(), ticket.getDescripcion(),
            ticket.getPrioridad(), ticket.getEstado(), ticket.getCreadoEn(), ticket.getActualizadoEn());
    }
}
