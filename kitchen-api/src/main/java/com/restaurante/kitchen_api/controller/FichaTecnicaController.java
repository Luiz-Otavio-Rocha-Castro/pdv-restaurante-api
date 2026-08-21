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

import com.restaurante.kitchen_api.dto.FichaTecnicaDTO;
import com.restaurante.kitchen_api.dto.request.FichaTecnicaRequest;
import com.restaurante.kitchen_api.dto.response.FichaTecnicaResponse;
import com.restaurante.kitchen_api.service.FichaTecnicaService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/fichas-tecnicas")
@RequiredArgsConstructor
public class FichaTecnicaController {

    private final FichaTecnicaService fichaTecnicaService;
    private final ModelMapper mapper;

    @GetMapping
    public List<FichaTecnicaResponse> listarTodas() {
        return fichaTecnicaService.listarTodas().stream()
                .map(dto -> mapper.map(dto, FichaTecnicaResponse.class))
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public FichaTecnicaResponse listarFichaTecnica(@PathVariable Integer id) {
        return mapper.map(fichaTecnicaService.listarFichaTecnica(id), FichaTecnicaResponse.class);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FichaTecnicaResponse adicionarFichaTecnica(@RequestBody FichaTecnicaRequest request) {
        FichaTecnicaDTO dto = mapper.map(request, FichaTecnicaDTO.class);
        return mapper.map(fichaTecnicaService.adicionarFichaTecnica(dto), FichaTecnicaResponse.class);
    }

    @PutMapping("/{id}")
    public FichaTecnicaResponse editarFichaTecnica(@RequestBody FichaTecnicaRequest request, @PathVariable Integer id) {
        FichaTecnicaDTO dto = mapper.map(request, FichaTecnicaDTO.class);
        return mapper.map(fichaTecnicaService.editarFichaTecnica(dto, id), FichaTecnicaResponse.class);
    }

    @DeleteMapping("/{id}")
    public String deletarFichaTecnica(@PathVariable Integer id) {
        return fichaTecnicaService.deletarFichaTecnica(id);
    }

}
