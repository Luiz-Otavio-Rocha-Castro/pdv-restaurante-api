package com.restaurante.kitchen_api.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.restaurante.kitchen_api.dto.MovimentacaoEstoqueDTO;
import com.restaurante.kitchen_api.service.MovimentacaoEstoqueService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/movimentacoes")
@RequiredArgsConstructor
public class MovimentacaoEstoqueController {

    private final MovimentacaoEstoqueService movimentacaoService;

    @GetMapping
    public List<MovimentacaoEstoqueDTO> listarTodas() {
        return movimentacaoService.listarTodas();
    }

    @GetMapping("/{id}")
    public MovimentacaoEstoqueDTO listarMovimentacao(@PathVariable Integer id) {
        return movimentacaoService.listarMovimentacao(id);
    }

    @GetMapping("/insumo/{idInsumo}")
    public List<MovimentacaoEstoqueDTO> listarPorInsumo(@PathVariable Integer idInsumo) {
        return movimentacaoService.listarPorInsumo(idInsumo);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MovimentacaoEstoqueDTO adicionarMovimentacao(@RequestBody MovimentacaoEstoqueDTO movDTO) {
        return movimentacaoService.adicionarMovimentacao(movDTO);
    }

    @DeleteMapping("/{id}")
    public String deletarMovimentacao(@PathVariable Integer id) {
        return movimentacaoService.deletarMovimentacao(id);
    }

}
