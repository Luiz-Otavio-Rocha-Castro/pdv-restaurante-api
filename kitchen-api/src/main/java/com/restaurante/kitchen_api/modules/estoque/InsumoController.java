package com.restaurante.kitchen_api.modules.estoque;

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

import com.restaurante.kitchen_api.modules.estoque.dto.InsumoDtos.Request;
import com.restaurante.kitchen_api.modules.estoque.dto.InsumoDtos.Response;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/insumos")
@RequiredArgsConstructor
public class InsumoController {

    private final InsumoService insumoService;

    @GetMapping
    public List<Response> listarTodos() {
        return insumoService.listarTodos();
    }

    @GetMapping("/{id}")
    public Response listarInsumo(@PathVariable Long id) {
        return insumoService.listarInsumo(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Response adicionarInsumo(@RequestBody Request request) {
        return insumoService.adicionarInsumo(request);
    }

    @PutMapping("/{id}")
    public Response editarInsumo(@RequestBody Request request, @PathVariable Long id) {
        return insumoService.editarInsumo(request, id);
    }

    @DeleteMapping("/{id}")
    public String deletarInsumo(@PathVariable Long id) {
        return insumoService.deletarInsumo(id);
    }
}
