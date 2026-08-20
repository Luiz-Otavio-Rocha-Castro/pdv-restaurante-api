package com.restaurante.kitchen_api.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.restaurante.kitchen_api.model.TipoMovimentacao;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MovimentacaoEstoqueDTO {

    private Integer id;

    private Integer idInsumo;

    private LocalDateTime data;

    private BigDecimal quantidade;

    private TipoMovimentacao tipo;

}
