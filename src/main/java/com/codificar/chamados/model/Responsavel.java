package com.codificar.chamados.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "responsaveis")
@Getter
@Setter
@NoArgsConstructor
public class Responsavel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String nome;

    @Column
    private String email;

    @Column
    private String setor;

    @OneToMany(mappedBy = "responsavel", fetch = FetchType.LAZY)
    private List<Chamado> chamados;

    public Responsavel(String nome, String email, String setor) {
        this.nome = nome;
        this.email = email;
        this.setor = setor;
    }

    public long getChamadosEmAbertoCount() {
        if (chamados == null) return 0;
        return chamados.stream()
                .filter(c -> c.getStatus().isEmAberto())
                .count();
    }
}