package com.infnet.pet_friends.application.command;

import com.infnet.pet_friends.application.command.base.BaseCommand;

import java.util.UUID;

public class PedidoCriadoCommand extends BaseCommand {
    private final UUID clienteId;
    private final String descricao;

    public PedidoCriadoCommand(UUID clienteId, String descricao){
        super();
        this.clienteId = clienteId;
        this.descricao = descricao;
    }

    public UUID getClienteId(){
        return clienteId;
    }

    public String getDescricao(){
        return descricao;
    }
}
