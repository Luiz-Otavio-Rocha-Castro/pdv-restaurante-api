package com.restaurante.kitchen_api.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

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
public class PedidoResponse {

    private Integer id;

    private Integer idMesa;

    private Integer idUsuario;

    private LocalDateTime hora;

    private BigDecimal valorTotal;

    private StatusPedido status;

    private FormaDePag pagamento;

    private BigDecimal troco;

    private BigDecimal valorPago;

}
