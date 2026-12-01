package com.neri.tickets.service;

import com.neri.tickets.dto.TicketDtos.CrearTicketRequest;
import com.neri.tickets.model.EstadoTicket;
import com.neri.tickets.model.Prioridad;
import com.neri.tickets.model.Ticket;
import com.neri.tickets.repository.TicketRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TicketServiceTest {
    @Mock
    private TicketRepository repository;

    @InjectMocks
    private TicketService service;

    @Test
    void crearTicketLoDejaAbiertoYRecortaEspacios() {
        when(repository.save(any(Ticket.class))).thenAnswer(invocacion -> invocacion.getArgument(0));

        var response = service.crear(new CrearTicketRequest(
            "  No puedo entrar  ", "  La aplicación muestra un error al iniciar sesión.  ", Prioridad.ALTA));

        assertThat(response.titulo()).isEqualTo("No puedo entrar");
        assertThat(response.descripcion()).isEqualTo("La aplicación muestra un error al iniciar sesión.");
        assertThat(response.prioridad()).isEqualTo(Prioridad.ALTA);
        assertThat(response.estado()).isEqualTo(EstadoTicket.ABIERTO);
        verify(repository).save(any(Ticket.class));
    }

    @Test
    void resumenCuentaTicketsPorEstado() {
        Ticket abierto = new Ticket("A", "Caso A", Prioridad.BAJA);
        Ticket progreso = new Ticket("B", "Caso B", Prioridad.MEDIA);
        progreso.setEstado(EstadoTicket.EN_PROGRESO);
        Ticket resuelto = new Ticket("C", "Caso C", Prioridad.ALTA);
        resuelto.setEstado(EstadoTicket.RESUELTO);
        when(repository.findAll()).thenReturn(List.of(abierto, progreso, resuelto));

        var resumen = service.resumen();

        assertThat(resumen.total()).isEqualTo(3);
        assertThat(resumen.abiertos()).isEqualTo(1);
        assertThat(resumen.enProgreso()).isEqualTo(1);
        assertThat(resumen.resueltos()).isEqualTo(1);
    }
}
