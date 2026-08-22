package com.restaurante.kitchen_api.modules.pedido;

import java.util.List;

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

import com.restaurante.kitchen_api.modules.pedido.dto.PedidoDtos.Request;
import com.restaurante.kitchen_api.modules.pedido.dto.PedidoDtos.Response;

import com.restaurante.kitchen_api.modules.pedido.enums.StatusPedido;

import org.springframework.http.HttpStatus;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoService pedidoService;

    @GetMapping
    public List<Response> listarTodos() {
        return pedidoService.listarTodos();
    }

    @GetMapping("/{id}")
    public Response listarPedido(@PathVariable Long id) {
        return pedidoService.listarPedido(id);
    }

    @GetMapping("/status")
    public List<Response> listarPorStatus(@RequestParam StatusPedido status) {
        return pedidoService.listarPedidoStatus(status);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Response adicionarPedido(@RequestBody Request request) {
        return pedidoService.adicionarPedido(request);
    }

    @PutMapping("/{id}")
    public Response editarPedido(@RequestBody Request request, @PathVariable Long id) {
        return pedidoService.editarPedido(request, id);
    }

    @DeleteMapping("/{id}")
    public String deletarPedido(@PathVariable Long id) {
        return pedidoService.deletarPedido(id);
    }
}
