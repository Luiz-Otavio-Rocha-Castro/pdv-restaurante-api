package com.restaurante.kitchen_api.shared.globalException;

import java.time.LocalDateTime;

public record ErroResposta(
    LocalDateTime data,
    Integer status,
    String mensagem
) {}
