package com.restaurante.kitchen_api.controller;

import java.util.List;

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
import com.restaurante.kitchen_api.service.InsumoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/insumos")
@RequiredArgsConstructor
public class InsumoController {

    private final InsumoService insumoService;

    @GetMapping
    public List<InsumoDTO> listarTodos() {
        return insumoService.listarTodos();
    }

    @GetMapping("/{id}")
    public InsumoDTO listarInsumo(@PathVariable Integer id) {
        return insumoService.listarInsumo(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public InsumoDTO adicionarInsumo(@RequestBody InsumoDTO insumoDTO) {
        return insumoService.adicionarInsumo(insumoDTO);
    }

    @PutMapping("/{id}")
    public InsumoDTO editarInsumo(@RequestBody InsumoDTO insumoDTO, @PathVariable Integer id) {
        return insumoService.editarInsumo(insumoDTO, id);
    }

    @DeleteMapping("/{id}")
    public String deletarInsumo(@PathVariable Integer id) {
        return insumoService.deletarInsumo(id);
    }

}
