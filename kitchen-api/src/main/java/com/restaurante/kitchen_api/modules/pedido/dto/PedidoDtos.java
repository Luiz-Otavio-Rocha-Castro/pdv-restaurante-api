package com.restaurante.kitchen_api.modules.pedido.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.restaurante.kitchen_api.modules.pedido.Pedido;
import com.restaurante.kitchen_api.modules.pedido.enums.TipoPedido;

import jakarta.validation.constraints.NotNull;

public final class PedidoDtos {

    public record CreateRequest(
            Long idMesa,
            @NotNull Long idUsuario,
            Long idCliente,
            @NotNull TipoPedido tipoPedido,
            Integer quantidadePessoas,
            BigDecimal taxaServico,
            BigDecimal taxaEntrega,
            BigDecimal desconto,
            String enderecoEntrega,
            String bairroEntrega,
            String referenciaEntrega
    ) {}

    public record UpdateRequest(
            Long idMesa,
            Long idUsuario,
            Long idCliente,
            TipoPedido tipoPedido,
            Integer quantidadePessoas,
            BigDecimal taxaServico,
            BigDecimal taxaEntrega,
            BigDecimal desconto,
            String enderecoEntrega,
            String bairroEntrega,
            String referenciaEntrega
    ) {}

    public record CancelRequest(
            @NotNull String motivoCancelamento
    ) {}

    public record Response(
            Long id,
            Long idMesa,
            Long idUsuario,
            Long idCliente,
            TipoPedido tipoPedido,
            String status,
            String motivoCancelamento,
            LocalDateTime dataCriacao,
            Integer quantidadePessoas,
            BigDecimal valorTotal,
            BigDecimal taxaServico,
            BigDecimal taxaEntrega,
            BigDecimal desconto,
            String enderecoEntrega,
            String bairroEntrega,
            String referenciaEntrega
    ) {
        public static Response from(Pedido pedido) {
            return new Response(
                    pedido.getId(),
                    pedido.getMesa() != null ? pedido.getMesa().getId() : null,
                    pedido.getUsuario() != null ? pedido.getUsuario().getId() : null,
                    pedido.getCliente() != null ? pedido.getCliente().getId() : null,
                    pedido.getTipoPedido(),
                    pedido.getStatus() != null ? pedido.getStatus().name() : null,
                    pedido.getMotivoCancelamento(),
                    pedido.getDataCriacao(),
                    pedido.getQuantidadePessoas(),
                    pedido.getValorTotal(),
                    pedido.getTaxaServico(),
                    pedido.getTaxaEntrega(),
                    pedido.getDesconto(),
                    pedido.getEnderecoEntrega(),
                    pedido.getBairroEntrega(),
                    pedido.getReferenciaEntrega()
            );
        }
    }

    private PedidoDtos() {}
}
