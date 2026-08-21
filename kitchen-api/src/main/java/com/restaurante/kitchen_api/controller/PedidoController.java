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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.restaurante.kitchen_api.dto.PedidoDTO;
import com.restaurante.kitchen_api.dto.request.PedidoRequest;
import com.restaurante.kitchen_api.dto.response.PedidoResponse;
import com.restaurante.kitchen_api.model.StatusPedido;
import com.restaurante.kitchen_api.service.PedidoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoService pedidoService;
    private final ModelMapper mapper;

    @GetMapping
    public List<PedidoResponse> listarTodos() {
        return pedidoService.listarTodos().stream()
                .map(dto -> mapper.map(dto, PedidoResponse.class))
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public PedidoResponse listarPedido(@PathVariable Integer id) {
        return mapper.map(pedidoService.listarPedido(id), PedidoResponse.class);
    }

    @GetMapping("/status")
    public List<PedidoResponse> listarPorStatus(@RequestParam StatusPedido status) {
        return pedidoService.listarPedidoStatus(status).stream()
                .map(dto -> mapper.map(dto, PedidoResponse.class))
                .collect(Collectors.toList());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PedidoResponse adicionarPedido(@RequestBody PedidoRequest request) {
        PedidoDTO dto = mapper.map(request, PedidoDTO.class);
        return mapper.map(pedidoService.adicionarPedido(dto), PedidoResponse.class);
    }

    @PutMapping("/{id}")
    public PedidoResponse editarPedido(@RequestBody PedidoRequest request, @PathVariable Integer id) {
        PedidoDTO dto = mapper.map(request, PedidoDTO.class);
        return mapper.map(pedidoService.editarPedido(dto, id), PedidoResponse.class);
    }

    @DeleteMapping("/{id}")
    public String deletarPedido(@PathVariable Integer id) {
        return pedidoService.deletarPedido(id);
    }

}
