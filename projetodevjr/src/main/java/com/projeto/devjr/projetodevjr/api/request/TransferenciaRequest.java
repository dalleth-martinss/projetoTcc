package com.projeto.devjr.projetodevjr.api.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder(toBuilder = true)
@NoArgsConstructor
public class TransferenciaRequest extends TransacaoRequest {

    @NotBlank(message = "Conta destino é obrigatória")
    @NotNull(message = "Conta destino é obrigatória")
    private String contaDestino;

}
