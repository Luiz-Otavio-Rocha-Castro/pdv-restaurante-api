package com.restaurante.kitchen_api.dto;

import com.restaurante.kitchen_api.model.StatusMesa;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MesaDTO {

    private Integer id;

    private StatusMesa statusMesa;

    private Integer idEmpresa;

}
