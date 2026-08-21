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

import com.restaurante.kitchen_api.dto.FichaTecnicaDTO;
import com.restaurante.kitchen_api.service.FichaTecnicaService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/fichas-tecnicas")
@RequiredArgsConstructor
public class FichaTecnicaController {

    private final FichaTecnicaService fichaTecnicaService;

    @GetMapping
    public List<FichaTecnicaDTO> listarTodas() {
        return fichaTecnicaService.listarTodas();
    }

    @GetMapping("/{id}")
    public FichaTecnicaDTO listarFichaTecnica(@PathVariable Integer id) {
        return fichaTecnicaService.listarFichaTecnica(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FichaTecnicaDTO adicionarFichaTecnica(@RequestBody FichaTecnicaDTO fichaDTO) {
        return fichaTecnicaService.adicionarFichaTecnica(fichaDTO);
    }

    @PutMapping("/{id}")
    public FichaTecnicaDTO editarFichaTecnica(@RequestBody FichaTecnicaDTO fichaDTO, @PathVariable Integer id) {
        return fichaTecnicaService.editarFichaTecnica(fichaDTO, id);
    }

    @DeleteMapping("/{id}")
    public String deletarFichaTecnica(@PathVariable Integer id) {
        return fichaTecnicaService.deletarFichaTecnica(id);
    }

}
