package com.restaurante.kitchen_api.dto.request;

import java.math.BigDecimal;

import com.restaurante.kitchen_api.model.TipoMovimentacao;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MovimentacaoEstoqueRequest {

    private Integer idInsumo;

    private BigDecimal quantidade;

    private TipoMovimentacao tipo;

}
