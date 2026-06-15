package com.codificar.chamados.repository;

import com.codificar.chamados.enums.Prioridade;
import com.codificar.chamados.enums.Status;
import com.codificar.chamados.model.Chamado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChamadoRepository extends JpaRepository<Chamado, Long> {

    @Query("""
        SELECT c FROM Chamado c
        LEFT JOIN FETCH c.responsavel r
        WHERE (:status IS NULL OR c.status = :status)
          AND (:prioridade IS NULL OR c.prioridade = :prioridade)
          AND (:responsavelId IS NULL OR r.id = :responsavelId)
          AND (:busca IS NULL OR LOWER(c.titulo) LIKE LOWER(CONCAT('%', :busca, '%'))
               OR LOWER(c.descricao) LIKE LOWER(CONCAT('%', :busca, '%')))
        ORDER BY
            CASE c.prioridade WHEN 'ALTA' THEN 1 WHEN 'MEDIA' THEN 2 ELSE 3 END,
            c.dataAbertura DESC
    """)
    List<Chamado> findWithFilters(
            @Param("status") Status status,
            @Param("prioridade") Prioridade prioridade,
            @Param("responsavelId") Long responsavelId,
            @Param("busca") String busca
    );
}