package com.restaurante.kitchen_api.modules.produto.dto;

import java.math.BigDecimal;

import com.restaurante.kitchen_api.modules.produto.Produto;

public final class ProdutoDtos {

    public record Request(
            String nome,
            BigDecimal custo,
            String categoria,
            Long idEmpresa
    ) {}

    public record Response(
            Long id,
            String nome,
            BigDecimal custo,
            String categoria,
            Long idEmpresa
    ) {
        public static Response from(Produto produto) {
            return new Response(
                    produto.getId(),
                    produto.getNome(),
                    produto.getCusto(),
                    produto.getCategoria(),
                    produto.getIdEmpresa()
            );
        }
    }

    private ProdutoDtos() {}
}
