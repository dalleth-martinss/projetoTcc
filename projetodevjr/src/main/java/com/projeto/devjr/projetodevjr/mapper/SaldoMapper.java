package com.projeto.devjr.projetodevjr.mapper;

import com.projeto.devjr.projetodevjr.api.response.SaldoResponse;

import java.math.BigDecimal;

public class SaldoMapper {

    public static SaldoResponse toSaldoResponse(BigDecimal saldoResponse) {
        return SaldoResponse.builder()
                .saldo(saldoResponse)
                .build();
    }
}
