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

import com.restaurante.kitchen_api.dto.InsumoDTO;
import com.restaurante.kitchen_api.dto.request.InsumoRequest;
import com.restaurante.kitchen_api.dto.response.InsumoResponse;
import com.restaurante.kitchen_api.service.InsumoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/insumos")
@RequiredArgsConstructor
public class InsumoController {

    private final InsumoService insumoService;
    private final ModelMapper mapper;

    @GetMapping
    public List<InsumoResponse> listarTodos() {
        return insumoService.listarTodos().stream()
                .map(dto -> mapper.map(dto, InsumoResponse.class))
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public InsumoResponse listarInsumo(@PathVariable Integer id) {
        return mapper.map(insumoService.listarInsumo(id), InsumoResponse.class);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public InsumoResponse adicionarInsumo(@RequestBody InsumoRequest request) {
        InsumoDTO dto = mapper.map(request, InsumoDTO.class);
        return mapper.map(insumoService.adicionarInsumo(dto), InsumoResponse.class);
    }

    @PutMapping("/{id}")
    public InsumoResponse editarInsumo(@RequestBody InsumoRequest request, @PathVariable Integer id) {
        InsumoDTO dto = mapper.map(request, InsumoDTO.class);
        return mapper.map(insumoService.editarInsumo(dto, id), InsumoResponse.class);
    }

    @DeleteMapping("/{id}")
    public String deletarInsumo(@PathVariable Integer id) {
        return insumoService.deletarInsumo(id);
    }

}
