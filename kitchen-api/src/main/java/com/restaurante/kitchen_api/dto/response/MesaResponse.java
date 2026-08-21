package com.restaurante.kitchen_api.dto.response;

import com.restaurante.kitchen_api.model.StatusMesa;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MesaResponse {

    private Integer id;

    private StatusMesa statusMesa;

    private Integer idEmpresa;

}
