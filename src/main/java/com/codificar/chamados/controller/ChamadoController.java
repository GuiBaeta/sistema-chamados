package com.codificar.chamados.controller;

import com.codificar.chamados.dto.ChamadoDTO;
import com.codificar.chamados.enums.Prioridade;
import com.codificar.chamados.enums.Status;
import com.codificar.chamados.model.Chamado;
import com.codificar.chamados.service.ChamadoService;
import com.codificar.chamados.service.ResponsavelService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/chamados")
@RequiredArgsConstructor
public class ChamadoController {

    private final ChamadoService chamadoService;
    private final ResponsavelService responsavelService;

    @GetMapping
    public String listar(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String prioridade,
            @RequestParam(required = false) Long responsavelId,
            @RequestParam(required = false) String busca,
            Model model) {

        model.addAttribute("chamados", chamadoService.listar(status, prioridade, responsavelId, busca));
        model.addAttribute("responsaveis", responsavelService.listarTodos());
        model.addAttribute("statusList", Status.values());
        model.addAttribute("prioridadeList", Prioridade.values());
        model.addAttribute("filtroStatus", status);
        model.addAttribute("filtroPrioridade", prioridade);
        model.addAttribute("filtroResponsavelId", responsavelId);
        model.addAttribute("filtroBusca", busca);
        return "chamados/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("chamadoDTO", new ChamadoDTO());
        model.addAttribute("responsaveis", responsavelService.listarTodos());
        model.addAttribute("prioridadeList", Prioridade.values());
        return "chamados/form";
    }

    @PostMapping("/novo")
    public String criar(
            @Valid @ModelAttribute("chamadoDTO") ChamadoDTO dto,
            BindingResult result,
            Model model,
            RedirectAttributes redirectAttrs) {

        if (result.hasErrors()) {
            model.addAttribute("responsaveis", responsavelService.listarTodos());
            model.addAttribute("prioridadeList", Prioridade.values());
            return "chamados/form";
        }

        try {
            Chamado criado = chamadoService.criar(dto);
            redirectAttrs.addFlashAttribute("sucesso", "Chamado #" + criado.getId() + " aberto com sucesso!");
        } catch (Exception e) {
            redirectAttrs.addFlashAttribute("erro", "Erro ao criar chamado: " + e.getMessage());
        }
        return "redirect:/chamados";
    }

    @GetMapping("/{id}")
    public String visualizar(@PathVariable Long id, Model model) {
        model.addAttribute("chamado", chamadoService.buscarPorId(id));
        return "chamados/detalhe";
    }

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model) {
        Chamado chamado = chamadoService.buscarPorId(id);
        ChamadoDTO dto = toDTO(chamado);
        model.addAttribute("chamadoDTO", dto);
        model.addAttribute("chamado", chamado);
        model.addAttribute("responsaveis", responsavelService.listarTodos());
        model.addAttribute("prioridadeList", Prioridade.values());
        model.addAttribute("statusList", Status.values());
        return "chamados/form";
    }

    @PostMapping("/{id}/editar")
    public String atualizar(
            @PathVariable Long id,
            @Valid @ModelAttribute("chamadoDTO") ChamadoDTO dto,
            BindingResult result,
            Model model,
            RedirectAttributes redirectAttrs) {

        if (result.hasErrors()) {
            model.addAttribute("chamado", chamadoService.buscarPorId(id));
            model.addAttribute("responsaveis", responsavelService.listarTodos());
            model.addAttribute("prioridadeList", Prioridade.values());
            model.addAttribute("statusList", Status.values());
            return "chamados/form";
        }

        try {
            chamadoService.atualizar(id, dto);
            redirectAttrs.addFlashAttribute("sucesso", "Chamado #" + id + " atualizado com sucesso!");
        } catch (Exception e) {
            redirectAttrs.addFlashAttribute("erro", "Erro ao atualizar: " + e.getMessage());
        }
        return "redirect:/chamados/" + id;
    }

    @PostMapping("/{id}/deletar")
    public String deletar(@PathVariable Long id, RedirectAttributes redirectAttrs) {
        try {
            chamadoService.deletar(id);
            redirectAttrs.addFlashAttribute("sucesso", "Chamado excluído com sucesso.");
        } catch (Exception e) {
            redirectAttrs.addFlashAttribute("erro", "Erro ao excluir: " + e.getMessage());
        }
        return "redirect:/chamados";
    }

    private ChamadoDTO toDTO(Chamado chamado) {
        ChamadoDTO dto = new ChamadoDTO();
        dto.setId(chamado.getId());
        dto.setTitulo(chamado.getTitulo());
        dto.setDescricao(chamado.getDescricao());
        dto.setPrioridade(chamado.getPrioridade());
        dto.setStatus(chamado.getStatus());
        dto.setSolicitante(chamado.getSolicitante());
        if (chamado.getResponsavel() != null) {
            dto.setResponsavelId(chamado.getResponsavel().getId());
        }
        return dto;
    }
}