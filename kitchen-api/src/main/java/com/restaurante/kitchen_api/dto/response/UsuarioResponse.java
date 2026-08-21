package com.restaurante.kitchen_api.dto.response;

import com.restaurante.kitchen_api.model.Perfil;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioResponse {

    private Integer id;

    private String login;

    private Perfil perfil;

}
