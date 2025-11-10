package com.infnet.pet_friends.domain.agendamento;

import com.infnet.pet_friends.domain.shared.EventPublisher;

import java.time.LocalDateTime;
import java.util.UUID;

public class Agendamento {

    private final UUID id;
    private final UUID veterinarioId;
    private final UUID clienteId;
    private final UUID petId;
    private final LocalDateTime dataHora;
    private StatusAgendamento status;
    private final EventPublisher eventPublisher;

    public Agendamento(UUID veterinarioId, UUID clienteId, UUID petId, LocalDateTime dataHora, EventPublisher eventPublisher) {
        this.id = UUID.randomUUID();
        this.veterinarioId = veterinarioId;
        this.clienteId = clienteId;
        this.petId = petId;
        this.dataHora = dataHora;
        this.status = StatusAgendamento.PENDENTE;
        this.eventPublisher = eventPublisher;
    }

    public void confirmar() {
        if (status != StatusAgendamento.PENDENTE) {
            throw new IllegalStateException("O agendamento já foi processado.");
        }
        this.status = StatusAgendamento.CONFIRMADO;

        AgendamentoConfirmadoEvent evento = new AgendamentoConfirmadoEvent(id, veterinarioId, clienteId, dataHora);
        eventPublisher.publish(evento);
    }

    public void cancelar() {
        if (status == StatusAgendamento.CONFIRMADO) {
            throw new IllegalStateException("Não é possível cancelar um agendamento já confirmado.");
        }
        this.status = StatusAgendamento.CANCELADO;
    }

    public UUID getId() { return id; }
    public UUID getVeterinarioId() { return veterinarioId; }
    public UUID getClienteId() { return clienteId; }
    public UUID getPetId() { return petId; }
    public LocalDateTime getDataHora() { return dataHora; }
    public StatusAgendamento getStatus() { return status; }
}

