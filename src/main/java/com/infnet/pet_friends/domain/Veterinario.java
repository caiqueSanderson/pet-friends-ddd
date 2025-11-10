package com.infnet.pet_friends.domain;

import java.util.UUID;

public class Veterinario {
    private final UUID id;
    private String nome;
    private String crmv;
    private boolean ativo;

    public Veterinario(String nome, String crmv) {
        this.id = UUID.randomUUID();
        this.nome = nome;
        this.crmv = crmv;
        this.ativo = true;
    }

    public void desativar() {
        this.ativo = false;
    }

    public UUID getId() { return id; }
    public String getNome() { return nome; }
    public String getCrmv() { return crmv; }
    public boolean isAtivo() { return ativo; }
}
