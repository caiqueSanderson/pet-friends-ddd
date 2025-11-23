package com.infnet.pet_friends.application.event.handler;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.infnet.pet_friends.application.event.PedidoCriadoEvent;
import com.infnet.pet_friends.domain.pedido.PedidoAggregate;
import com.infnet.pet_friends.application.command.PedidoCriadoCommand;
import com.infnet.pet_friends.infrastructure.events.StoredEvent;
import com.infnet.pet_friends.infrastructure.repository.StoredEventRepository;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class PedidoCommandHandler {
    private final StoredEventRepository eventStore;
    private final ObjectMapper mapper = new ObjectMapper();

    public PedidoCommandHandler(StoredEventRepository eventStore){
        this.eventStore = eventStore;
    }

    public void handle(PedidoCriadoCommand command) {
        PedidoAggregate aggregate = PedidoAggregate.create(
                command.getClienteId(),
                command.getDescricao()
        );

        PedidoCriadoEvent event = new PedidoCriadoEvent(
                UUID.randomUUID(),
                command.getClienteId(),
                command.getDescricao()
        );

        try {
            String json = mapper.writeValueAsString(event);

            StoredEvent stored = new StoredEvent(
                    "Pedido",
                    event.getEventName(),
                    json,
                    event.getOccurredOn()
            );

            eventStore.save(stored);

        } catch (Exception e) {
            throw new RuntimeException("Erro ao serializar evento PedidoCriadoEvent", e);
        }
    }
}
