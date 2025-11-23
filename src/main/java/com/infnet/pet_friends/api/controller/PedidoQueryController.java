package com.infnet.pet_friends.api.controller;

import com.infnet.pet_friends.application.query.PedidoQueryService;
import com.infnet.pet_friends.infrastructure.events.StoredEvent;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/pedidos/eventos")
public class PedidoQueryController {
    private final PedidoQueryService service;

    public PedidoQueryController(PedidoQueryService service) {
        this.service = service;
    }

    @GetMapping
    public List<StoredEvent> listarEventos() {
        return service.listarEventos();
    }

    @GetMapping("/{id}")
    public StoredEvent buscarPorId(@PathVariable String id) {
        return service.buscarPorId(id);
    }
}
