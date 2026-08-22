package com.restaurante.kitchen_api.modules.estoque.ficha;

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

import com.restaurante.kitchen_api.modules.estoque.ficha.dto.FichaTecnicaDtos.Request;
import com.restaurante.kitchen_api.modules.estoque.ficha.dto.FichaTecnicaDtos.Response;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/fichas-tecnicas")
@RequiredArgsConstructor
public class FichaTecnicaController {

    private final FichaTecnicaService fichaTecnicaService;

    @GetMapping
    public List<Response> listarTodas() {
        return fichaTecnicaService.listarTodas();
    }

    @GetMapping("/{id}")
    public Response listarFichaTecnica(@PathVariable Long id) {
        return fichaTecnicaService.listarFichaTecnica(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Response adicionarFichaTecnica(@RequestBody Request request) {
        return fichaTecnicaService.adicionarFichaTecnica(request);
    }

    @PutMapping("/{id}")
    public Response editarFichaTecnica(@RequestBody Request request, @PathVariable Long id) {
        return fichaTecnicaService.editarFichaTecnica(request, id);
    }

    @DeleteMapping("/{id}")
    public String deletarFichaTecnica(@PathVariable Long id) {
        return fichaTecnicaService.deletarFichaTecnica(id);
    }
}
