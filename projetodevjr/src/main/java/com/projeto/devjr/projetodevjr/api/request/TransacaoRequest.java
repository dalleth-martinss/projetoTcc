package com.projeto.devjr.projetodevjr.api.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;

@Data
@SuperBuilder(toBuilder = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
@NoArgsConstructor
public class TransacaoRequest {

    @NotNull(message = "Valor da transação é obrigatório ")

    private BigDecimal valorTransacao;
    @NotBlank(message = "Conta é obrigatória")
    @NotNull(message = "Conta é obrigatória")
    private String conta;
    private String descricaoTransacao;
}
