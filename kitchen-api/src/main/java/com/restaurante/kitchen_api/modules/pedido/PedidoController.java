package com.restaurante.kitchen_api.modules.pedido;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.restaurante.kitchen_api.modules.pedido.dto.PedidoDtos.CancelRequest;
import com.restaurante.kitchen_api.modules.pedido.dto.PedidoDtos.CreateRequest;
import com.restaurante.kitchen_api.modules.pedido.dto.PedidoDtos.Response;
import com.restaurante.kitchen_api.modules.pedido.dto.PedidoDtos.UpdateRequest;

import com.restaurante.kitchen_api.modules.pedido.enums.StatusPedido;

import org.springframework.http.HttpStatus;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoService pedidoService;

    @GetMapping
    public Page<Response> listarTodos(@PageableDefault(size = 20) Pageable pageable) {
        return pedidoService.listarTodos(pageable);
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
    public Response adicionarPedido(@RequestBody @Valid CreateRequest request) {
        return pedidoService.adicionarPedido(request);
    }

    @PutMapping("/{id}")
    public Response editarPedido(@RequestBody @Valid UpdateRequest request, @PathVariable Long id) {
        return pedidoService.editarPedido(request, id);
    }

    @PatchMapping("/{id}/cancelar")
    public Response cancelarPedido(@RequestBody @Valid CancelRequest request, @PathVariable Long id) {
        return pedidoService.cancelarPedido(request, id);
    }
}
