package com.projeto.devjr.projetodevjr.api.request;

import com.projeto.devjr.projetodevjr.enums.TipoTransacao;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ExtratoCriteriaRequest {

    private String numeroConta;
    private TipoTransacao tipoTransacao;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private String ordem;
}
