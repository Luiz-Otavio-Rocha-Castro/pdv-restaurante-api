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

import com.restaurante.kitchen_api.dto.MesaDTO;
import com.restaurante.kitchen_api.service.MesaService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/mesas")
@RequiredArgsConstructor
public class MesaController {

    private final MesaService mesaService;

    @GetMapping
    public List<MesaDTO> listarTodas() {
        return mesaService.listarTodas();
    }

    @GetMapping("/{id}")
    public MesaDTO listarMesa(@PathVariable Integer id) {
        return mesaService.listarMesa(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MesaDTO adicionarMesa(@RequestBody MesaDTO mesaDTO) {
        return mesaService.adicionarMesa(mesaDTO);
    }

    @PutMapping("/{id}")
    public MesaDTO editarMesa(@RequestBody MesaDTO mesaDTO, @PathVariable Integer id) {
        return mesaService.editarMesa(mesaDTO, id);
    }

    @DeleteMapping("/{id}")
    public String deletarMesa(@PathVariable Integer id) {
        return mesaService.deletarMesa(id);
    }

}
