package com.restaurante.kitchen_api.modules.pedido.enums;

import java.util.List;

public enum StatusPedido {
    CONCLUIDO(List.of()),
    CANCELADO(List.of()),
    ENTREGUE(List.of(CONCLUIDO, CANCELADO)),
    EM_PREPARO(List.of(ENTREGUE, CANCELADO)),
    PENDENTE(List.of(EM_PREPARO, CANCELADO));

    private final List<StatusPedido> proximosStatusPermitidos;

    StatusPedido(List<StatusPedido> proximosStatusPermitidos) {
        this.proximosStatusPermitidos = proximosStatusPermitidos;
    }

    public List<StatusPedido> getProximosStatusPermitidos() {
        return proximosStatusPermitidos;
    }

    public boolean podeTransicionarPara(StatusPedido proximoStatus) {
        return proximosStatusPermitidos.contains(proximoStatus);
    }
}
