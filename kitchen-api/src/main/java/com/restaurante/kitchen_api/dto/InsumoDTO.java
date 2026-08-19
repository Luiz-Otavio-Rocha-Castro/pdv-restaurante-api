package com.restaurante.kitchen_api.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InsumoDTO {

    private Integer id;

    private String nome;

    private BigDecimal quantidadeAtual;

    private BigDecimal quantidadeMinima;

    private String unidadeMedida;

    private Integer idEmpresa;

}
