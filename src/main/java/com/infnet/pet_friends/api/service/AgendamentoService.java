package com.infnet.pet_friends.api.service;

import com.infnet.pet_friends.domain.agendamento.Agendamento;
import com.infnet.pet_friends.domain.agendamento.AgendamentoConfirmadoEvent;
import com.infnet.pet_friends.domain.shared.EventPublisher;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class AgendamentoService {
    private final EventPublisher publisher;

    public AgendamentoService(EventPublisher  publisher) {
        this.publisher = publisher;
    }

    public void criarAgendamento(UUID veterinarioId, UUID clienteId, UUID petId, LocalDateTime dataHora) {
        Agendamento agendamento = new Agendamento(veterinarioId, clienteId, petId, dataHora, publisher);
        agendamento.confirmar();
        System.out.println("Agendamento confirmado: " + agendamento.getId());
    }
}
