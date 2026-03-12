package com.projeto.devjr.projetodevjr.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.math.BigDecimal;

@ResponseStatus(HttpStatus.FORBIDDEN)
public class LimitDailyForWithdrawException extends RuntimeException {
    public LimitDailyForWithdrawException(BigDecimal novoTotalSacado) {
        super(getMessage(novoTotalSacado));
    }

    private static String getMessage(BigDecimal novoTotalSacado) {
        return String.format("O limite diário de saque permitido é R$5000,00. Valor total de saque de hoje (R$ %.2f)",
                novoTotalSacado);
    }
}
