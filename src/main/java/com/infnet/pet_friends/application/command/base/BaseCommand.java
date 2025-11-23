package com.infnet.pet_friends.application.command.base;

import java.util.UUID;

public abstract class BaseCommand {
    private final UUID commandID;

    protected BaseCommand(){
        this.commandID = UUID.randomUUID();
    }

    public UUID getCommandID() {
        return commandID;
    }
}
