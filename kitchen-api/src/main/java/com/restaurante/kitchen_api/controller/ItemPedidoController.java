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

import com.restaurante.kitchen_api.dto.ItemPedidoDTO;
import com.restaurante.kitchen_api.dto.request.ItemPedidoRequest;
import com.restaurante.kitchen_api.dto.response.ItemPedidoResponse;
import com.restaurante.kitchen_api.model.StatusItemPedido;
import com.restaurante.kitchen_api.service.ItemPedidoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/itens-pedido")
@RequiredArgsConstructor
public class ItemPedidoController {

    private final ItemPedidoService itemPedidoService;
    private final ModelMapper mapper;

    @GetMapping
    public List<ItemPedidoResponse> listarTodos() {
        return itemPedidoService.listarTodos().stream()
                .map(dto -> mapper.map(dto, ItemPedidoResponse.class))
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ItemPedidoResponse listarItemPedido(@PathVariable Integer id) {
        return mapper.map(itemPedidoService.listarItemPedido(id), ItemPedidoResponse.class);
    }

    @GetMapping("/pedido/{idPedido}")
    public List<ItemPedidoResponse> listarPorPedido(@PathVariable Integer idPedido) {
        return itemPedidoService.listarPorPedido(idPedido).stream()
                .map(dto -> mapper.map(dto, ItemPedidoResponse.class))
                .collect(Collectors.toList());
    }

    @GetMapping("/status")
    public List<ItemPedidoResponse> listarPorStatus(@RequestParam StatusItemPedido status) {
        return itemPedidoService.listarPorStatus(status).stream()
                .map(dto -> mapper.map(dto, ItemPedidoResponse.class))
                .collect(Collectors.toList());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ItemPedidoResponse adicionarItemPedido(@RequestBody ItemPedidoRequest request) {
        ItemPedidoDTO dto = mapper.map(request, ItemPedidoDTO.class);
        return mapper.map(itemPedidoService.adicionarItemPedido(dto), ItemPedidoResponse.class);
    }

    @PutMapping("/{id}")
    public ItemPedidoResponse editarItemPedido(@RequestBody ItemPedidoRequest request, @PathVariable Integer id) {
        ItemPedidoDTO dto = mapper.map(request, ItemPedidoDTO.class);
        return mapper.map(itemPedidoService.editarItemPedido(dto, id), ItemPedidoResponse.class);
    }

    @DeleteMapping("/{id}")
    public String deletarItemPedido(@PathVariable Integer id) {
        return itemPedidoService.deletarItemPedido(id);
    }

}
