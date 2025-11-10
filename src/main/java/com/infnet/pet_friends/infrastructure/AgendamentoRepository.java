package com.infnet.pet_friends.infrastructure;

import com.infnet.pet_friends.domain.agendamento.Agendamento;

import java.util.*;

public class AgendamentoRepository {
    private final Map<UUID, Agendamento> banco = new HashMap<>();

    public void salvar(Agendamento agendamento) {
        banco.put(agendamento.getId(), agendamento);
    }

    public Optional<Agendamento> buscarPorId(UUID id) {
        return Optional.ofNullable(banco.get(id));
    }

    public List<Agendamento> listarTodos() {
        return new ArrayList<>(banco.values());
    }
}
