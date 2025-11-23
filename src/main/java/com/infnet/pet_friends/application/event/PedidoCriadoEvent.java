package com.infnet.pet_friends.application.event;

import com.infnet.pet_friends.application.event.base.BaseEvent;

import java.util.UUID;

public class PedidoCriadoEvent extends BaseEvent {
    private final UUID pedidoId;
    private final UUID clienteId;
    private final String descricao;

    public PedidoCriadoEvent(UUID pedidoId, UUID clienteId, String descricao){
        super();
        this.pedidoId = pedidoId;
        this.clienteId = clienteId;
        this.descricao = descricao;
    }

    @Override
    public String getEventName(){
        return "PedidoCriadoEvent";
    }

    public UUID getPedidoId(){
        return pedidoId;
    }

    public UUID getClienteId(){
        return clienteId;
    }

    public String getDescricao(){
        return descricao;
    }
}
