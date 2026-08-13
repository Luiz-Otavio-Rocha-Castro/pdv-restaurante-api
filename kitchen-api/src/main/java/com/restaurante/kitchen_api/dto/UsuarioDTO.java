package com.restaurante.kitchen_api.dto;

import com.restaurante.kitchen_api.model.Perfil;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioDTO {

    private Integer id;

    private String login;

    private String password;

    @Enumerated(EnumType.STRING)
    private Perfil perfil;
}
