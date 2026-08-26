package com.restaurante.kitchen_api.modules.pedido.item.dto;

import java.math.BigDecimal;

import com.restaurante.kitchen_api.modules.pedido.item.ItemPedido;
import com.restaurante.kitchen_api.modules.pedido.item.enums.StatusItemPedido;

import jakarta.validation.constraints.NotNull;

public final class ItemPedidoDtos {

    public record CreateRequest(
            @NotNull Long idPedido,
            Long idProduto,
            Long idItemPai,
            BigDecimal quantidade,
            BigDecimal valor,
            String observacao
    ) {}

    public record UpdateRequest(
            Long idPedido,
            Long idProduto,
            Long idItemPai,
            BigDecimal quantidade,
            BigDecimal valor,
            StatusItemPedido status,
            String observacao
    ) {}

    public record Response(
            Long id,
            Long idPedido,
            Long idProduto,
            Long idItemPai,
            BigDecimal quantidade,
            BigDecimal valor,
            StatusItemPedido status,
            String observacao
    ) {
        public static Response from(ItemPedido item) {
            return new Response(
                    item.getId(),
                    item.getPedido() != null ? item.getPedido().getId() : null,
                    item.getProduto() != null ? item.getProduto().getId() : null,
                    item.getItemPai() != null ? item.getItemPai().getId() : null,
                    item.getQuantidade(),
                    item.getValor(),
                    item.getStatus(),
                    item.getObservacao()
            );
        }
    }

    private ItemPedidoDtos() {}
}
