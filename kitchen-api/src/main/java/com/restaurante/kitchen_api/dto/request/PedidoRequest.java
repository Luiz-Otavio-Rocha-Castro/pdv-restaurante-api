package com.restaurante.kitchen_api.dto.request;

import java.math.BigDecimal;

import com.restaurante.kitchen_api.model.FormaDePag;
import com.restaurante.kitchen_api.model.StatusPedido;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PedidoRequest {

    private Integer idMesa;

    private Integer idUsuario;

    private BigDecimal valorTotal;

    private StatusPedido status;

    private FormaDePag pagamento;

    private BigDecimal valorPago;

}
