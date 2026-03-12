package com.projeto.devjr.projetodevjr.api.response;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

@EqualsAndHashCode(callSuper = true)
@Data
@SuperBuilder(toBuilder = true)
public class TransferenciaResponse extends TransacaoResponse {

    private String transacaoDestinoId;
    private String numeroContaDestino;

}
