package com.restaurante.kitchen_api.modules.pedido.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.restaurante.kitchen_api.modules.pedido.Pedido;
import com.restaurante.kitchen_api.modules.pedido.enums.StatusPedido;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

public final class PedidoDtos {

    public record CreatePresencialRequest(
            @NotNull Long idMesa,
            @NotNull Long idUsuario,
            String nomeCliente,
            String telefoneCliente,
            Integer quantidadePessoas,
            @DecimalMin("0.00") BigDecimal taxaServico,
            @DecimalMin("0.00") BigDecimal desconto
    ) {}

    public record CreateDeliveryRequest(
            @NotNull Long idCliente,
            Integer quantidadePessoas,
            @DecimalMin("0.00") BigDecimal taxaEntrega,
            @DecimalMin("0.00") BigDecimal desconto,
            @NotNull String enderecoEntrega,
            @NotNull String bairroEntrega,
            String referenciaEntrega
    ) {}

    public record UpdateRequest(
            Long idMesa,
            Long idUsuario,
            Long idCliente,
            Integer quantidadePessoas,
            @DecimalMin("0.00") BigDecimal taxaServico,
            @DecimalMin("0.00") BigDecimal taxaEntrega,
            @DecimalMin("0.00") BigDecimal desconto,
            String enderecoEntrega,
            String bairroEntrega,
            String referenciaEntrega
    ) {}

    public record CancelRequest(
            @NotNull String motivoCancelamento
    ) {}

    public record StatusPedidoRequest(
            @NotNull StatusPedido status
    ) {}

    public record Response(
            Long id,
            Long idMesa,
            Long idUsuario,
            Long idCliente,
            String tipoPedido,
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
                    pedido.getTipoPedido() != null ? pedido.getTipoPedido().name() : null,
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
