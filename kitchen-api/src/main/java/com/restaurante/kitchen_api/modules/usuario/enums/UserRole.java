package com.restaurante.kitchen_api.modules.usuario.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum UserRole {
    GARCOM("ROLE_GARCOM"),
    CAIXA("ROLE_CAIXA"),
    GERENTE("ROLE_GERENTE"),
    COZINHA("ROLE_COZINHA"),
    ADMIN("ROLE_ADMIN");

    private final String authority;
}
