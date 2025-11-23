package com.infnet.pet_friends.application.query;

import com.infnet.pet_friends.infrastructure.events.StoredEvent;
import com.infnet.pet_friends.infrastructure.repository.StoredEventRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoQueryService {
    private final StoredEventRepository eventStore;

    public PedidoQueryService(StoredEventRepository eventStore){
        this.eventStore = eventStore;
    }

    public List<StoredEvent> listarEventos() {
        return eventStore.findByAggregateType("Pedido");
    }

    public StoredEvent buscarPorId(String id) {
        return eventStore.findById(id)
                .orElseThrow(() -> new RuntimeException("Evento não encontrado: " + id));
    }
}
