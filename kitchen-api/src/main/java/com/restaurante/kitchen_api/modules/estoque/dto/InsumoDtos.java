package com.restaurante.kitchen_api.modules.estoque.dto;

import java.math.BigDecimal;

import com.restaurante.kitchen_api.modules.estoque.Insumo;

public final class InsumoDtos {

    public record Request(
            String nome,
            BigDecimal quantidadeAtual,
            BigDecimal quantidadeMinima,
            String unidadeMedida,
            Long idEmpresa
    ) {}

    public record Response(
            Long id,
            String nome,
            BigDecimal quantidadeAtual,
            BigDecimal quantidadeMinima,
            String unidadeMedida,
            Long idEmpresa
    ) {
        public static Response from(Insumo insumo) {
            return new Response(
                    insumo.getId(),
                    insumo.getNome(),
                    insumo.getQuantidadeAtual(),
                    insumo.getQuantidadeMinima(),
                    insumo.getUnidadeMedida(),
                    insumo.getIdEmpresa()
            );
        }
    }

    private InsumoDtos() {}
}
