package com.restaurante.kitchen_api.dto.request;

import com.restaurante.kitchen_api.model.Perfil;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioRequest {

    private String login;

    private String password;

    private Perfil perfil;

}
