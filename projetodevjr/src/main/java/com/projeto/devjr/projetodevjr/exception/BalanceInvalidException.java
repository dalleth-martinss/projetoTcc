package com.projeto.devjr.projetodevjr.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.math.BigDecimal;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class BalanceInvalidException extends RuntimeException {
    public BalanceInvalidException(BigDecimal saldoAtual, BigDecimal valorTransacao) {
        super(getMessage(saldoAtual, valorTransacao));
    }

    private static String getMessage(BigDecimal saldoAtual, BigDecimal valorTransacao) {
        return String.format("Saldo insuficiente. Saldo atual: R$ %.2f, Valor da transação: R$ %.2f",
                saldoAtual, valorTransacao);
    }
}
