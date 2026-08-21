package com.restaurante.kitchen_api.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.restaurante.kitchen_api.dto.MovimentacaoEstoqueDTO;
import com.restaurante.kitchen_api.dto.request.MovimentacaoEstoqueRequest;
import com.restaurante.kitchen_api.dto.response.MovimentacaoEstoqueResponse;
import com.restaurante.kitchen_api.service.MovimentacaoEstoqueService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/movimentacoes")
@RequiredArgsConstructor
public class MovimentacaoEstoqueController {

    private final MovimentacaoEstoqueService movimentacaoService;
    private final ModelMapper mapper;

    @GetMapping
    public List<MovimentacaoEstoqueResponse> listarTodas() {
        return movimentacaoService.listarTodas().stream()
                .map(dto -> mapper.map(dto, MovimentacaoEstoqueResponse.class))
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public MovimentacaoEstoqueResponse listarMovimentacao(@PathVariable Integer id) {
        return mapper.map(movimentacaoService.listarMovimentacao(id), MovimentacaoEstoqueResponse.class);
    }

    @GetMapping("/insumo/{idInsumo}")
    public List<MovimentacaoEstoqueResponse> listarPorInsumo(@PathVariable Integer idInsumo) {
        return movimentacaoService.listarPorInsumo(idInsumo).stream()
                .map(dto -> mapper.map(dto, MovimentacaoEstoqueResponse.class))
                .collect(Collectors.toList());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MovimentacaoEstoqueResponse adicionarMovimentacao(@RequestBody MovimentacaoEstoqueRequest request) {
        MovimentacaoEstoqueDTO dto = mapper.map(request, MovimentacaoEstoqueDTO.class);
        return mapper.map(movimentacaoService.adicionarMovimentacao(dto), MovimentacaoEstoqueResponse.class);
    }

    @DeleteMapping("/{id}")
    public String deletarMovimentacao(@PathVariable Integer id) {
        return movimentacaoService.deletarMovimentacao(id);
    }

}
