package com.restaurante.kitchen_api.dto.request;

import com.restaurante.kitchen_api.model.StatusMesa;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MesaRequest {

    private StatusMesa statusMesa;

    private Integer idEmpresa;

}
