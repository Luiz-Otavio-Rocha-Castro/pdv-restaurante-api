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

import com.restaurante.kitchen_api.dto.MesaDTO;
import com.restaurante.kitchen_api.dto.request.MesaRequest;
import com.restaurante.kitchen_api.dto.response.MesaResponse;
import com.restaurante.kitchen_api.service.MesaService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/mesas")
@RequiredArgsConstructor
public class MesaController {

    private final MesaService mesaService;
    private final ModelMapper mapper;

    @GetMapping
    public List<MesaResponse> listarTodas() {
        return mesaService.listarTodas().stream()
                .map(dto -> mapper.map(dto, MesaResponse.class))
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public MesaResponse listarMesa(@PathVariable Integer id) {
        return mapper.map(mesaService.listarMesa(id), MesaResponse.class);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MesaResponse adicionarMesa(@RequestBody MesaRequest request) {
        MesaDTO dto = mapper.map(request, MesaDTO.class);
        return mapper.map(mesaService.adicionarMesa(dto), MesaResponse.class);
    }

    @PutMapping("/{id}")
    public MesaResponse editarMesa(@RequestBody MesaRequest request, @PathVariable Integer id) {
        MesaDTO dto = mapper.map(request, MesaDTO.class);
        return mapper.map(mesaService.editarMesa(dto, id), MesaResponse.class);
    }

    @DeleteMapping("/{id}")
    public String deletarMesa(@PathVariable Integer id) {
        return mesaService.deletarMesa(id);
    }

}
