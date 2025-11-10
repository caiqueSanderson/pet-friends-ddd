package com.infnet.pet_friends.domain.agendamento;

import com.infnet.pet_friends.domain.shared.DomainEvent;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.UUID;

public class AgendamentoConfirmadoEvent extends DomainEvent {
    private final UUID agendamentoId;
    private final UUID veterinarioId;
    private final UUID clienteId;
    private final LocalDateTime dataHora;
    private final Instant occurredOn;

    public AgendamentoConfirmadoEvent(UUID agendamentoId, UUID veterinarioId, UUID clienteId, LocalDateTime dataHora) {
        this.agendamentoId = agendamentoId;
        this.veterinarioId = veterinarioId;
        this.clienteId = clienteId;
        this.dataHora = dataHora;
        this.occurredOn = Instant.now();
    }

    public UUID getAgendamentoId() { return agendamentoId; }
    public UUID getVeterinarioId() { return veterinarioId; }
    public UUID getClienteId() { return clienteId; }
    public LocalDateTime getDataHora() { return dataHora; }

    @Override
    public Instant occurredOn() {
        return occurredOn;
    }
}
