package com.restaurante.kitchen_api.modules.mesa.dto;

import com.restaurante.kitchen_api.modules.mesa.Mesa;

public final class MesaDtos {

    public record Request(
            String numero,
            Long idEmpresa
    ) {}

    public record Response(
            Long id,
            String numero,
            Long idEmpresa
    ) {
        public static Response from(Mesa mesa) {
            return new Response(
                    mesa.getId(),
                    mesa.getNumero(),
                    mesa.getIdEmpresa()
            );
        }
    }

    private MesaDtos() {}
}
