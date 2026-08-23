package com.restaurante.kitchen_api.shared.globalexception;

import java.time.LocalDateTime;

public record ErroResposta(
    LocalDateTime data,
    Integer status,
    String mensagem
) {}
