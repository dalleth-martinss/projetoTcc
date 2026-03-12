package com.projeto.devjr.projetodevjr.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.math.BigDecimal;

@ResponseStatus(HttpStatus.FORBIDDEN)
public class LimitDailyForDepositException extends RuntimeException {
    public LimitDailyForDepositException(BigDecimal valorTransacao) {
        super(getMessage(valorTransacao));
    }

    private static String getMessage(BigDecimal valorTransacao) {
        return String.format("O limite diário de deposito permitido é R$ 20000,00. Valor total de depositos de hoje  (R$ %.2f)",
                valorTransacao);
    }
}
