package com.codificar.chamados.service;

import com.codificar.chamados.model.Responsavel;
import com.codificar.chamados.repository.ResponsavelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ResponsavelService {

    private final ResponsavelRepository repository;

    public List<Responsavel> listarTodos() {
        return repository.findAll();
    }

    public Responsavel buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Responsável não encontrado: " + id));
    }

    /**
     * Retorna o responsável com menos chamados em aberto para distribuição automática.
     * Caso não haja nenhum, lança exceção orientando o cadastro.
     */
    public Responsavel buscarResponsavelMenosOcupado() {
        return repository.findResponsavelComMenosChamadosEmAberto()
                .orElseThrow(() -> new IllegalStateException("Nenhum responsável cadastrado no sistema."));
    }
}