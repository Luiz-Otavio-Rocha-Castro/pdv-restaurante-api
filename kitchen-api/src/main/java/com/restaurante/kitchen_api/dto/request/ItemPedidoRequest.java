package com.restaurante.kitchen_api.dto.request;

import java.math.BigDecimal;

import com.restaurante.kitchen_api.model.StatusItemPedido;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ItemPedidoRequest {

    private Integer idPedido;

    private Integer idProduto;

    private Integer quantidade;

    private BigDecimal valor;

    private StatusItemPedido status;

}
