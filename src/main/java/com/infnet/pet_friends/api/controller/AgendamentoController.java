package com.infnet.pet_friends.api.controller;

import com.infnet.pet_friends.api.service.AgendamentoService;
import com.infnet.pet_friends.domain.shared.EventPublisher;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.UUID;


@RestController
@RequestMapping("/agendamentos")
public class AgendamentoController {
    private final AgendamentoService service;

    public AgendamentoController(AgendamentoService service) {
        this.service = service;
    }

    @PostMapping
    public String criarAgendamento(@RequestParam UUID veterinarioId,
                                   @RequestParam UUID clienteId,
                                   @RequestParam UUID petId) {
        service.criarAgendamento(veterinarioId, clienteId, petId, LocalDateTime.now());
        return "Agendamento criado com sucesso!";
    }
}
