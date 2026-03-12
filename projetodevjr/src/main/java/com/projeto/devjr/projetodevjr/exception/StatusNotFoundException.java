package com.projeto.devjr.projetodevjr.exception;




public class StatusNotFoundException extends RuntimeException {

    public StatusNotFoundException(String numeroConta, String statusConta) {
        super(getMessage(numeroConta, statusConta));
    }

    private static String getMessage(String numeroConta, String statusConta) {
        return String.format("Conta %s não está ativa. Status atual: %s", numeroConta, statusConta);
    }
}
