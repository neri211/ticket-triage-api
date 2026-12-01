package com.neri.tickets.dto;

import com.neri.tickets.model.EstadoTicket;
import com.neri.tickets.model.Prioridad;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

public final class TicketDtos {
    private TicketDtos() { }

    public record CrearTicketRequest(
        @NotBlank @Size(max = 120) String titulo,
        @NotBlank @Size(max = 2000) String descripcion,
        @NotNull Prioridad prioridad
    ) { }

    public record ActualizarTicketRequest(
        @NotBlank @Size(max = 120) String titulo,
        @NotBlank @Size(max = 2000) String descripcion,
        @NotNull Prioridad prioridad
    ) { }

    public record CambiarEstadoRequest(@NotNull EstadoTicket estado) { }

    public record TicketResponse(
        Long id, String titulo, String descripcion, Prioridad prioridad,
        EstadoTicket estado, LocalDateTime creadoEn, LocalDateTime actualizadoEn
    ) { }

    public record ResumenResponse(long total, long abiertos, long enProgreso, long resueltos) { }
}
