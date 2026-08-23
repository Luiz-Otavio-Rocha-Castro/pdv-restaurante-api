package com.restaurante.kitchen_api.modules.estoque.movimentacao.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.restaurante.kitchen_api.modules.estoque.movimentacao.MovimentacaoEstoque;
import com.restaurante.kitchen_api.modules.estoque.enums.TipoMovimentacao;

public final class MovimentacaoDtos {

    public record Request(
            Long idInsumo,
            BigDecimal quantidade,
            TipoMovimentacao tipo
    ) {}

    public record Response(
            Long id,
            Long idInsumo,
            LocalDateTime data,
            BigDecimal quantidade,
            TipoMovimentacao tipo
    ) {
        public static Response from(MovimentacaoEstoque mov) {
            return new Response(
                    mov.getId(),
                    mov.getInsumo() != null ? mov.getInsumo().getId() : null,
                    mov.getData(),
                    mov.getQuantidade(),
                    mov.getTipo()
            );
        }
    }

    private MovimentacaoDtos() {}
}
