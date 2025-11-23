package com.infnet.pet_friends.domain.pedido;

import com.infnet.pet_friends.application.event.PedidoCriadoEvent;

import java.util.UUID;

public class PedidoAggregate {
    private UUID pedidoId;
    private UUID clienteId;
    private String descricao;

    public PedidoAggregate(){}

    public static PedidoAggregate create(UUID clienteId, String descricao){
        PedidoAggregate aggregate = new PedidoAggregate();
        return aggregate;
    }

    public void apply(PedidoCriadoEvent event){
        this.pedidoId = event.getPedidoId();
        this.clienteId = event.getClienteId();
        this.descricao = event.getDescricao();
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
