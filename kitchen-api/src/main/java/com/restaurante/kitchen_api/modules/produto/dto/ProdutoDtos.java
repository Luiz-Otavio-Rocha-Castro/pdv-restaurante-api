package com.restaurante.kitchen_api.modules.produto.dto;

import java.math.BigDecimal;

import com.restaurante.kitchen_api.modules.produto.Produto;

import jakarta.validation.constraints.NotNull;

public final class ProdutoDtos {

    public record Request(
            String nome,
            BigDecimal custo,
            @NotNull BigDecimal preco,
            String categoria,
            Long idEmpresa
    ) {}

    public record Response(
            Long id,
            String nome,
            BigDecimal custo,
            BigDecimal preco,
            String categoria,
            Long idEmpresa
    ) {
        public static Response from(Produto produto) {
            return new Response(
                    produto.getId(),
                    produto.getNome(),
                    produto.getCusto(),
                    produto.getPreco(),
                    produto.getCategoria(),
                    produto.getIdEmpresa()
            );
        }
    }

    private ProdutoDtos() {}
}
