package com.restaurante.kitchen_api.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.restaurante.kitchen_api.model.FormaDePag;
import com.restaurante.kitchen_api.model.Mesa;
import com.restaurante.kitchen_api.model.StatusPedido;
import com.restaurante.kitchen_api.model.Usuario;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PedidoDTO {
   
    private Integer id;
    
    private Mesa mesa;

    private Usuario usuario;

    private BigDecimal valorTotal;

    private LocalDateTime hora = LocalDateTime.now();
    
    private StatusPedido status;

    private FormaDePag pagamento;

    private BigDecimal troco;

    private BigDecimal valorPago;
}
