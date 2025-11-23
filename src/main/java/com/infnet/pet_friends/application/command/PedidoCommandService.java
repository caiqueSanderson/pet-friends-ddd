package com.infnet.pet_friends.application.command;

import com.infnet.pet_friends.application.event.handler.PedidoCommandHandler;
import org.springframework.stereotype.Service;

@Service
public class PedidoCommandService {
    private final PedidoCommandHandler handler;

    public PedidoCommandService(PedidoCommandHandler handler){
        this.handler = handler;
    }

    public void execute(PedidoCriadoCommand command){
        handler.handle(command);
    }
}
