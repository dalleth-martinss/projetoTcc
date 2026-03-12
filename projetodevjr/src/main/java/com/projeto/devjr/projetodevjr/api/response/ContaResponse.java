package com.projeto.devjr.projetodevjr.api.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.projeto.devjr.projetodevjr.enums.StatusConta;
import com.projeto.devjr.projetodevjr.enums.TipoConta;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ContaResponse {
    private String id;
    private String usuarioId;
    private String agencia;
    private TipoConta tipoConta;
    private String numeroConta;
    private BigDecimal saldoAtual;
    private LocalDateTime dataCriacao;
    private StatusConta statusConta;

}
