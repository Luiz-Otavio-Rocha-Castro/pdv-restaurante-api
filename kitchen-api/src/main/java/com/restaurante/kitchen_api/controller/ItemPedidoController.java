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

import com.restaurante.kitchen_api.dto.ItemPedidoDTO;
import com.restaurante.kitchen_api.model.StatusItemPedido;
import com.restaurante.kitchen_api.service.ItemPedidoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/itens-pedido")
@RequiredArgsConstructor
public class ItemPedidoController {

    private final ItemPedidoService itemPedidoService;

    @GetMapping
    public List<ItemPedidoDTO> listarTodos() {
        return itemPedidoService.listarTodos();
    }

    @GetMapping("/{id}")
    public ItemPedidoDTO listarItemPedido(@PathVariable Integer id) {
        return itemPedidoService.listarItemPedido(id);
    }

    @GetMapping("/pedido/{idPedido}")
    public List<ItemPedidoDTO> listarPorPedido(@PathVariable Integer idPedido) {
        return itemPedidoService.listarPorPedido(idPedido);
    }

    @GetMapping("/status")
    public List<ItemPedidoDTO> listarPorStatus(@RequestParam StatusItemPedido status) {
        return itemPedidoService.listarPorStatus(status);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ItemPedidoDTO adicionarItemPedido(@RequestBody ItemPedidoDTO itemDTO) {
        return itemPedidoService.adicionarItemPedido(itemDTO);
    }

    @PutMapping("/{id}")
    public ItemPedidoDTO editarItemPedido(@RequestBody ItemPedidoDTO itemDTO, @PathVariable Integer id) {
        return itemPedidoService.editarItemPedido(itemDTO, id);
    }

    @DeleteMapping("/{id}")
    public String deletarItemPedido(@PathVariable Integer id) {
        return itemPedidoService.deletarItemPedido(id);
    }

}
