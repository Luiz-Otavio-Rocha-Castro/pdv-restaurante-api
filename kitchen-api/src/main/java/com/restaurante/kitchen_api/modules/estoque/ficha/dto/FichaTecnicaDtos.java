package com.restaurante.kitchen_api.modules.estoque.ficha.dto;

import java.math.BigDecimal;

import com.restaurante.kitchen_api.modules.estoque.ficha.FichaTecnica;

public final class FichaTecnicaDtos {

    public record Request(
            Long idProduto,
            Long idInsumo,
            BigDecimal qntdInsumo
    ) {}

    public record Response(
            Long id,
            Long idProduto,
            Long idInsumo,
            BigDecimal qntdInsumo
    ) {
        public static Response from(FichaTecnica ficha) {
            return new Response(
                    ficha.getId(),
                    ficha.getProduto() != null ? ficha.getProduto().getId() : null,
                    ficha.getInsumo() != null ? ficha.getInsumo().getId() : null,
                    ficha.getQntdInsumo()
            );
        }
    }

    private FichaTecnicaDtos() {}
}
