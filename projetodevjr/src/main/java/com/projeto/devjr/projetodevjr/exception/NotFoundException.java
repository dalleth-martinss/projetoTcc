package com.projeto.devjr.projetodevjr.exception;


public class NotFoundException extends RuntimeException {
    public NotFoundException(String id){
        super(getMessage(id));
    }

    private static String getMessage(String id) {
        return String.format("Conta não encontrada, por gentileza verifique novamente o Id informado");
    }
}
