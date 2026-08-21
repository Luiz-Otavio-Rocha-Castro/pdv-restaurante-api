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
public class FichaTecnicaResponse {

    private Integer id;

    private Integer idProduto;

    private Integer idInsumo;

    private BigDecimal qntdInsumo;

}
