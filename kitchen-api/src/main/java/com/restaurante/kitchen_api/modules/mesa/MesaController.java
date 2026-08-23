package com.restaurante.kitchen_api.modules.mesa;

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

import com.restaurante.kitchen_api.modules.mesa.dto.MesaDtos.Request;
import com.restaurante.kitchen_api.modules.mesa.dto.MesaDtos.Response;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/mesas")
@RequiredArgsConstructor
public class MesaController {

    private final MesaService mesaService;

    @GetMapping
    public List<Response> listarTodas() {
        return mesaService.listarTodas();
    }

    @GetMapping("/{id}")
    public Response listarMesa(@PathVariable Long id) {
        return mesaService.listarMesa(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Response adicionarMesa(@RequestBody Request request) {
        return mesaService.adicionarMesa(request);
    }

    @PutMapping("/{id}")
    public Response editarMesa(@RequestBody Request request, @PathVariable Long id) {
        return mesaService.editarMesa(request, id);
    }

    @DeleteMapping("/{id}")
    public String deletarMesa(@PathVariable Long id) {
        return mesaService.deletarMesa(id);
    }
}
