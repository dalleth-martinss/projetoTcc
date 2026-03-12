package com.projeto.devjr.projetodevjr.exception;

import java.math.BigDecimal;

public class ValueInvalidException extends RuntimeException {

    public ValueInvalidException(BigDecimal value) {
        super(getMessage(value));
    }

    private static String getMessage(BigDecimal value) {
        if (value == null) {
            return "O valor não pode ser null";
        } else if (value.compareTo(BigDecimal.ZERO) == 0) {
            return "O valor não pode ser zero";
        }
        return "Valor inválido";
    }

}
