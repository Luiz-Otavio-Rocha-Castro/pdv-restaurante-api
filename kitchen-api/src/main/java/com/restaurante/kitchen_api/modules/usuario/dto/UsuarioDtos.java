package com.restaurante.kitchen_api.modules.usuario.dto;

import com.restaurante.kitchen_api.modules.usuario.enums.PerfilUsuario;
import com.restaurante.kitchen_api.modules.usuario.Usuario;

public final class UsuarioDtos {

    public record Request(
            String login,
            String password,
            String nome,
            PerfilUsuario perfil
    ) {}

    public record Response(
            Long id,
            String login,
            String nome,
            PerfilUsuario perfil
    ) {
        public static Response from(Usuario usuario) {
            return new Response(
                    usuario.getId(),
                    usuario.getLogin(),
                    usuario.getNome(),
                    usuario.getPerfil()
            );
        }
    }

    private UsuarioDtos() {}
}
