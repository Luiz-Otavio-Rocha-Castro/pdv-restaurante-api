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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.restaurante.kitchen_api.dto.PedidoDTO;
import com.restaurante.kitchen_api.model.StatusPedido;
import com.restaurante.kitchen_api.service.PedidoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoService pedidoService;

    @GetMapping
    public List<PedidoDTO> listarTodos() {
        return pedidoService.listarTodos();
    }

    @GetMapping("/{id}")
    public PedidoDTO listarPedido(@PathVariable Integer id) {
        return pedidoService.listarPedido(id);
    }

    @GetMapping("/status")
    public List<PedidoDTO> listarPorStatus(@RequestParam StatusPedido status) {
        return pedidoService.listarPedidoStatus(status);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PedidoDTO adicionarPedido(@RequestBody PedidoDTO pedidoDTO) {
        return pedidoService.adicionarPedido(pedidoDTO);
    }

    @PutMapping("/{id}")
    public PedidoDTO editarPedido(@RequestBody PedidoDTO pedidoDTO, @PathVariable Integer id) {
        return pedidoService.editarPedido(pedidoDTO, id);
    }

    @DeleteMapping("/{id}")
    public String deletarPedido(@PathVariable Integer id) {
        return pedidoService.deletarPedido(id);
    }

}
