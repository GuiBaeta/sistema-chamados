package com.codificar.chamados.repository;

import com.codificar.chamados.model.Responsavel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ResponsavelRepository extends JpaRepository<Responsavel, Long> {

    /**
     * Retorna o responsável com menos chamados em aberto (ABERTO ou EM_ANDAMENTO).
     * Usado para distribuição automática equilibrada de chamados.
     */
    @Query("""
        SELECT r FROM Responsavel r
        LEFT JOIN r.chamados c ON c.status IN ('ABERTO', 'EM_ANDAMENTO')
        GROUP BY r.id
        ORDER BY COUNT(c.id) ASC
        LIMIT 1
    """)
    Optional<Responsavel> findResponsavelComMenosChamadosEmAberto();
}