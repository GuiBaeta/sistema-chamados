package com.codificar.chamados.enums;

public enum Prioridade {
    BAIXA("Baixa"),
    MEDIA("Média"),
    ALTA("Alta");

    private final String label;

    Prioridade(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}