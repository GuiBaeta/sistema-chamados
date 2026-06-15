package com.codificar.chamados.service;

import com.codificar.chamados.dto.ChamadoDTO;
import com.codificar.chamados.enums.Prioridade;
import com.codificar.chamados.enums.Status;
import com.codificar.chamados.model.Chamado;
import com.codificar.chamados.model.Responsavel;
import com.codificar.chamados.repository.ChamadoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ChamadoService {

    private final ChamadoRepository chamadoRepository;
    private final ResponsavelService responsavelService;

    public List<Chamado> listar(String statusStr, String prioridadeStr, Long responsavelId, String busca) {
        Status status = parseEnum(Status.class, statusStr);
        Prioridade prioridade = parseEnum(Prioridade.class, prioridadeStr);
        String buscaNorm = (busca == null || busca.isBlank()) ? null : busca.trim();
        return chamadoRepository.findWithFilters(status, prioridade, responsavelId, buscaNorm);
    }

    public Chamado buscarPorId(Long id) {
        return chamadoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Chamado não encontrado: " + id));
    }

    @Transactional
    public Chamado criar(ChamadoDTO dto) {
        Chamado chamado = new Chamado();
        preencherCampos(chamado, dto);
        chamado.setStatus(Status.ABERTO);
        return chamadoRepository.save(chamado);
    }

    @Transactional
    public Chamado atualizar(Long id, ChamadoDTO dto) {
        Chamado chamado = buscarPorId(id);
        preencherCampos(chamado, dto);
        if (dto.getStatus() != null) {
            chamado.setStatus(dto.getStatus());
        }
        return chamadoRepository.save(chamado);
    }

    @Transactional
    public void deletar(Long id) {
        Chamado chamado = buscarPorId(id);
        chamadoRepository.delete(chamado);
    }

    // --- helpers ---

    private void preencherCampos(Chamado chamado, ChamadoDTO dto) {
        chamado.setTitulo(dto.getTitulo());
        chamado.setDescricao(dto.getDescricao());
        chamado.setPrioridade(dto.getPrioridade());
        chamado.setSolicitante(dto.getSolicitante());

        Responsavel responsavel = resolverResponsavel(dto);
        chamado.setResponsavel(responsavel);
    }

    private Responsavel resolverResponsavel(ChamadoDTO dto) {
        if (dto.isAutoAtribuir()) {
            return responsavelService.buscarResponsavelMenosOcupado();
        }
        if (dto.getResponsavelId() != null) {
            return responsavelService.buscarPorId(dto.getResponsavelId());
        }
        return null;
    }

    private <E extends Enum<E>> E parseEnum(Class<E> clazz, String value) {
        if (value == null || value.isBlank()) return null;
        try {
            return Enum.valueOf(clazz, value.toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}