package com.codificar.chamados.dto;

import com.codificar.chamados.enums.Prioridade;
import com.codificar.chamados.enums.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ChamadoDTO {

    private Long id;

    @NotBlank(message = "O título é obrigatório")
    private String titulo;

    private String descricao;

    @NotNull(message = "A prioridade é obrigatória")
    private Prioridade prioridade;

    private Status status;

    private Long responsavelId;

    private String solicitante;

    /** Se true, o sistema atribui automaticamente o responsável com menos chamados em aberto */
    private boolean autoAtribuir;
}