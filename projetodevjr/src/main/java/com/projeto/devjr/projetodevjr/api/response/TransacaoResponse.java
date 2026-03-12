package com.projeto.devjr.projetodevjr.api.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.projeto.devjr.projetodevjr.enums.TipoTransacao;
import lombok.Data;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Data
@SuperBuilder(toBuilder = true)
public class TransacaoResponse {

    private String id;
    private TipoTransacao tipoTransacao;
    private BigDecimal valorTransacao;
    private LocalDateTime dataTransacao;
    private String conta;
    private String descricaoTransacao;

}
