package com.neri.tickets;

import com.neri.tickets.dto.TicketDtos.CrearTicketRequest;
import com.neri.tickets.dto.TicketDtos.TicketResponse;
import com.neri.tickets.model.Prioridad;
import com.neri.tickets.repository.TicketRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class TicketApiIntegrationTest {
    @Autowired TestRestTemplate http;
    @Autowired TicketRepository repository;

    @BeforeEach
    void limpiarBase() { repository.deleteAll(); }

    @Test
    void crearYConsultarTicket() {
        var request = new CrearTicketRequest("No puedo acceder", "La aplicación rechaza mi contraseña", Prioridad.ALTA);
        ResponseEntity<TicketResponse> creado = http.postForEntity("/api/tickets", request, TicketResponse.class);

        assertThat(creado.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(creado.getBody()).isNotNull();
        assertThat(creado.getBody().id()).isNotNull();
        assertThat(creado.getBody().estado().name()).isEqualTo("ABIERTO");

        ResponseEntity<TicketResponse> consultado = http.getForEntity(
            "/api/tickets/" + creado.getBody().id(), TicketResponse.class);
        assertThat(consultado.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(consultado.getBody().titulo()).isEqualTo("No puedo acceder");
    }
}
