package com.restaurante.kitchen_api.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.restaurante.kitchen_api.dto.ProdutoDTO;
import com.restaurante.kitchen_api.dto.request.ProdutoRequest;
import com.restaurante.kitchen_api.dto.response.ProdutoResponse;
import com.restaurante.kitchen_api.service.ProdutoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/produtos")
@RequiredArgsConstructor
public class ProdutoController {

    private final ProdutoService produtoService;
    private final ModelMapper mapper;

    @GetMapping
    public List<ProdutoResponse> listarTodos() {
        return produtoService.listarTodos().stream()
                .map(dto -> mapper.map(dto, ProdutoResponse.class))
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ProdutoResponse listarProduto(@PathVariable Integer id) {
        return mapper.map(produtoService.listarProduto(id), ProdutoResponse.class);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProdutoResponse adicionarProduto(@RequestBody ProdutoRequest request) {
        ProdutoDTO dto = mapper.map(request, ProdutoDTO.class);
        return mapper.map(produtoService.adicionarProduto(dto), ProdutoResponse.class);
    }

    @PutMapping("/{id}")
    public ProdutoResponse editarProduto(@RequestBody ProdutoRequest request, @PathVariable Integer id) {
        ProdutoDTO dto = mapper.map(request, ProdutoDTO.class);
        return mapper.map(produtoService.editarProduto(dto, id), ProdutoResponse.class);
    }

    @DeleteMapping("/{id}")
    public String deletarProduto(@PathVariable Integer id) {
        return produtoService.deletarProduto(id);
    }

}
