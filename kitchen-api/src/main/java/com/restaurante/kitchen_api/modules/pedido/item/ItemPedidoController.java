package com.restaurante.kitchen_api.modules.pedido.item;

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

import com.restaurante.kitchen_api.modules.pedido.item.enums.StatusItemPedido;
import com.restaurante.kitchen_api.modules.pedido.item.dto.ItemPedidoDtos.Request;
import com.restaurante.kitchen_api.modules.pedido.item.dto.ItemPedidoDtos.Response;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/itens-pedido")
@RequiredArgsConstructor
public class ItemPedidoController {

    private final ItemPedidoService itemPedidoService;

    @GetMapping
    public List<Response> listarTodos() {
        return itemPedidoService.listarTodos();
    }

    @GetMapping("/{id}")
    public Response listarItemPedido(@PathVariable Long id) {
        return itemPedidoService.listarItemPedido(id);
    }

    @GetMapping("/pedido/{idPedido}")
    public List<Response> listarPorPedido(@PathVariable Long idPedido) {
        return itemPedidoService.listarPorPedido(idPedido);
    }

    @GetMapping("/status")
    public List<Response> listarPorStatus(@RequestParam StatusItemPedido status) {
        return itemPedidoService.listarPorStatus(status);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Response adicionarItemPedido(@RequestBody Request request) {
        return itemPedidoService.adicionarItemPedido(request);
    }

    @PutMapping("/{id}")
    public Response editarItemPedido(@RequestBody Request request, @PathVariable Long id) {
        return itemPedidoService.editarItemPedido(request, id);
    }

    @DeleteMapping("/{id}")
    public String deletarItemPedido(@PathVariable Long id) {
        return itemPedidoService.deletarItemPedido(id);
    }
}
