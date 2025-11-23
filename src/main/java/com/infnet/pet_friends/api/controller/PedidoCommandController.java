package com.infnet.pet_friends.api.controller;

import com.infnet.pet_friends.application.command.PedidoCommandService;
import com.infnet.pet_friends.application.command.PedidoCriadoCommand;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/pedidos")
public class PedidoCommandController {
    private final PedidoCommandService service;

    public PedidoCommandController(PedidoCommandService service) {
        this.service = service;
    }

    @PostMapping
    public String criarPedido(
            @RequestParam UUID clienteId,
            @RequestParam String descricao
    ) {
        PedidoCriadoCommand command = new PedidoCriadoCommand(clienteId, descricao);
        service.execute(command);

        return "Pedido criado com sucesso!";
    }
}
