package com.restaurante.kitchen_api.dto.response;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProdutoResponse {

    private Integer id;

    private String nome;

    private BigDecimal custo;

    private String categoria;

    private Integer idEmpresa;

}
