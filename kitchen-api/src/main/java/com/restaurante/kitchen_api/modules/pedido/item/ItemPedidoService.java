package com.restaurante.kitchen_api.modules.pedido.item;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.restaurante.kitchen_api.modules.pedido.Pedido;
import com.restaurante.kitchen_api.modules.pedido.PedidoRepository;
import com.restaurante.kitchen_api.modules.pedido.PedidoService;
import com.restaurante.kitchen_api.modules.pedido.enums.StatusPedido;
import com.restaurante.kitchen_api.modules.pedido.item.enums.StatusItemPedido;
import com.restaurante.kitchen_api.modules.pedido.item.dto.ItemPedidoDtos.CreateRequest;
import com.restaurante.kitchen_api.modules.pedido.item.dto.ItemPedidoDtos.Response;
import com.restaurante.kitchen_api.modules.pedido.item.dto.ItemPedidoDtos.UpdateRequest;
import com.restaurante.kitchen_api.modules.produto.Produto;
import com.restaurante.kitchen_api.modules.produto.ProdutoRepository;
import com.restaurante.kitchen_api.shared.globalexception.RegraNegocioException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ItemPedidoService {

    private final ItemPedidoRepository itemPedidoRepository;
    private final PedidoRepository pedidoRepository;
    private final ProdutoRepository produtoRepository;
    private final PedidoService pedidoService;

    public List<Response> listarTodos() {
        return itemPedidoRepository.findAll().stream()
                .map(Response::from)
                .toList();
    }

    public Response listarItemPedido(Long id) {
        return itemPedidoRepository.findById(id)
                .map(Response::from)
                .orElseThrow(() -> new RegraNegocioException("Item do pedido nao existente", HttpStatus.NOT_FOUND));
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
        Pedido pedido = pedidoRepository.findById(request.idPedido())
                .orElseThrow(() -> new RegraNegocioException("Pedido nao existente", HttpStatus.NOT_FOUND));

        validarStatusPermitido(pedido);
        validarQuantidade(request.quantidade());

        Produto produto = produtoRepository.findById(request.idProduto())
                .orElseThrow(() -> new RegraNegocioException("Produto nao existente", HttpStatus.NOT_FOUND));

        ItemPedido item = new ItemPedido();
        item.setPedido(pedido);
        item.setProduto(produto);
        item.setItemPai(request.idItemPai() != null ? itemPedidoRepository.getReferenceById(request.idItemPai()) : null);
        item.setQuantidade(request.quantidade());
        item.setValor(produto.getPreco().multiply(request.quantidade()).setScale(2, RoundingMode.HALF_UP));
        item.setObservacao(request.observacao());

        itemPedidoRepository.save(item);
        pedidoService.recalcularValorTotal(pedido);

        return Response.from(item);
    }

    @Transactional
    public Response editarItemPedido(UpdateRequest request, Long id) {
        ItemPedido item = itemPedidoRepository.findById(id)
                .orElseThrow(() -> new RegraNegocioException("Item do pedido nao existente", HttpStatus.NOT_FOUND));

        Pedido pedido = item.getPedido();
        validarStatusPermitido(pedido);

        if (request.quantidade() != null) {
            validarQuantidade(request.quantidade());
            item.setQuantidade(request.quantidade());
        }
        if (request.status() != null) item.setStatus(request.status());
        if (request.observacao() != null) item.setObservacao(request.observacao());
        if (request.idProduto() != null) item.setProduto(produtoRepository.getReferenceById(request.idProduto()));
        if (request.idItemPai() != null) item.setItemPai(itemPedidoRepository.getReferenceById(request.idItemPai()));

        item.setValor(item.getProduto().getPreco().multiply(item.getQuantidade()).setScale(2, RoundingMode.HALF_UP));

        itemPedidoRepository.save(item);
        pedidoService.recalcularValorTotal(pedido);

        return Response.from(item);
    }

    private void validarQuantidade(BigDecimal quantidade) {
        if (quantidade == null || quantidade.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RegraNegocioException("Quantidade do item deve ser maior que zero", HttpStatus.BAD_REQUEST);
        }
    }

    private void validarStatusPermitido(Pedido pedido) {
        if (pedido.getStatus() != StatusPedido.PENDENTE && pedido.getStatus() != StatusPedido.EM_PREPARO) {
            throw new RegraNegocioException(
                "Nao e possivel alterar itens de pedido com status " + pedido.getStatus(),
                HttpStatus.BAD_REQUEST
            );
        }
    }
}
