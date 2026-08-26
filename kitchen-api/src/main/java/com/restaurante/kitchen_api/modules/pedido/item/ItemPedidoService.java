package com.restaurante.kitchen_api.modules.pedido.item;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.restaurante.kitchen_api.modules.pedido.PedidoRepository;
import com.restaurante.kitchen_api.modules.pedido.item.enums.StatusItemPedido;
import com.restaurante.kitchen_api.modules.pedido.item.dto.ItemPedidoDtos.CreateRequest;
import com.restaurante.kitchen_api.modules.pedido.item.dto.ItemPedidoDtos.Response;
import com.restaurante.kitchen_api.modules.pedido.item.dto.ItemPedidoDtos.UpdateRequest;
import com.restaurante.kitchen_api.modules.produto.ProdutoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ItemPedidoService {

    private final ItemPedidoRepository itemPedidoRepository;
    private final PedidoRepository pedidoRepository;
    private final ProdutoRepository produtoRepository;

    public List<Response> listarTodos() {
        return itemPedidoRepository.findAll().stream()
                .map(Response::from)
                .toList();
    }

    public Response listarItemPedido(Long id) {
        return itemPedidoRepository.findById(id)
                .map(Response::from)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Item do pedido não existente"));
    }

    public List<Response> listarPorPedido(Long idPedido) {
        return itemPedidoRepository.findByPedidoId(idPedido).stream()
                .map(Response::from)
                .toList();
    }

    public List<Response> listarPorStatus(StatusItemPedido status) {
        return itemPedidoRepository.findByStatus(status).stream()
                .map(Response::from)
                .toList();
    }

    @Transactional
    public Response adicionarItemPedido(CreateRequest request) {
        ItemPedido item = new ItemPedido();
        item.setPedido(pedidoRepository.getReferenceById(request.idPedido()));
        item.setProduto(request.idProduto() != null ? produtoRepository.getReferenceById(request.idProduto()) : null);
        item.setItemPai(request.idItemPai() != null ? itemPedidoRepository.getReferenceById(request.idItemPai()) : null);
        item.setQuantidade(request.quantidade());
        item.setValor(request.valor());
        item.setObservacao(request.observacao());
        return Response.from(itemPedidoRepository.save(item));
    }

    @Transactional
    public Response editarItemPedido(UpdateRequest request, Long id) {
        ItemPedido item = itemPedidoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Item do pedido não existente"));

        if (request.quantidade() != null) item.setQuantidade(request.quantidade());
        if (request.valor() != null) item.setValor(request.valor());
        if (request.status() != null) item.setStatus(request.status());
        if (request.observacao() != null) item.setObservacao(request.observacao());
        if (request.idPedido() != null) item.setPedido(pedidoRepository.getReferenceById(request.idPedido()));
        if (request.idProduto() != null) item.setProduto(produtoRepository.getReferenceById(request.idProduto()));
        if (request.idItemPai() != null) item.setItemPai(itemPedidoRepository.getReferenceById(request.idItemPai()));

        return Response.from(itemPedidoRepository.save(item));
    }
}
