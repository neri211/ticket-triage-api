package com.neri.tickets.controller;

import com.neri.tickets.dto.TicketDtos.ResumenResponse;
import com.neri.tickets.service.TicketService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/resumen")
public class ResumenController {
    private final TicketService service;
    public ResumenController(TicketService service) { this.service = service; }
    @GetMapping
    public ResumenResponse obtener() { return service.resumen(); }
}
