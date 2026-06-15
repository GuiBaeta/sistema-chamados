package com.codificar.chamados.enums;

public enum Status {
    ABERTO("Aberto"),
    EM_ANDAMENTO("Em Andamento"),
    RESOLVIDO("Resolvido"),
    FECHADO("Fechado");

    private final String label;

    Status(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    /**
     * Chamados "em aberto" são aqueles que ainda não foram concluídos.
     * Considera-se concluído quando o status é RESOLVIDO ou FECHADO.
     * Justificativa: RESOLVIDO = solução aplicada e validada; FECHADO = encerrado definitivamente.
     * ABERTO e EM_ANDAMENTO ainda demandam trabalho ativo do responsável.
     */
    public boolean isEmAberto() {
        return this == ABERTO || this == EM_ANDAMENTO;
    }
}