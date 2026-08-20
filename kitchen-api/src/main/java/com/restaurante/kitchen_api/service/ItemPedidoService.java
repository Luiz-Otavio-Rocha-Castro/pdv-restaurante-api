package com.restaurante.kitchen_api.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.restaurante.kitchen_api.dto.ItemPedidoDTO;
import com.restaurante.kitchen_api.model.ItemPedido;
import com.restaurante.kitchen_api.model.StatusItemPedido;
import com.restaurante.kitchen_api.repository.ItemPedidoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ItemPedidoService {

    private final ItemPedidoRepository itemPedidoRepository;
    private final ModelMapper mapper;

    public List<ItemPedidoDTO> listarTodos() {
        List<ItemPedido> itens = itemPedidoRepository.findAll();
        return itens.stream()
                .map(item -> mapper.map(item, ItemPedidoDTO.class))
                .collect(Collectors.toList());
    }

    public ItemPedidoDTO listarItemPedido(Integer id) {
        ItemPedido item = itemPedidoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Item do pedido não existente"));
        return mapper.map(item, ItemPedidoDTO.class);
    }

    public List<ItemPedidoDTO> listarPorPedido(Integer idPedido) {
        List<ItemPedido> itens = itemPedidoRepository.findByPedidoId(idPedido);
        return itens.stream()
                .map(item -> mapper.map(item, ItemPedidoDTO.class))
                .collect(Collectors.toList());
    }

    public List<ItemPedidoDTO> listarPorStatus(StatusItemPedido status) {
        List<ItemPedido> itens = itemPedidoRepository.findByStatus(status);
        return itens.stream()
                .map(item -> mapper.map(item, ItemPedidoDTO.class))
                .collect(Collectors.toList());
    }

    public ItemPedidoDTO adicionarItemPedido(ItemPedidoDTO itemDTO) {
        ItemPedido item = mapper.map(itemDTO, ItemPedido.class);
        item = itemPedidoRepository.save(item);
        return mapper.map(item, ItemPedidoDTO.class);
    }

    public ItemPedidoDTO editarItemPedido(ItemPedidoDTO itemDTO, Integer id) {
        ItemPedido item = itemPedidoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Item do pedido não existente"));

        itemDTO.setId(id);
        mapper.map(itemDTO, item);
        item = itemPedidoRepository.save(item);
        return mapper.map(item, ItemPedidoDTO.class);
    }

    public String deletarItemPedido(Integer id) {
        ItemPedido item = itemPedidoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Item do pedido não existente"));
        itemPedidoRepository.delete(item);
        return "Item do pedido deletado com sucesso";
    }

}
