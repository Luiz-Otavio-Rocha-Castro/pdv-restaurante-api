package com.restaurante.kitchen_api.modules.usuario.dto;

import com.restaurante.kitchen_api.modules.usuario.enums.UserRole;
import com.restaurante.kitchen_api.modules.usuario.Usuario;

public final class UsuarioDtos {

    public record Request(
            String login,
            String password,
            String nome,
            UserRole role
    ) {}

    public record Response(
            Long id,
            String login,
            String nome,
            UserRole role
    ) {
        public static Response from(Usuario usuario) {
            return new Response(
                    usuario.getId(),
                    usuario.getLogin(),
                    usuario.getNome(),
                    usuario.getRole()
            );
        }
    }

    private UsuarioDtos() {}
}
