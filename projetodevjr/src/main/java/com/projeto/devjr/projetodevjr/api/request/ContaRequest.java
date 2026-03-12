package com.projeto.devjr.projetodevjr.api.request;

import com.projeto.devjr.projetodevjr.enums.TipoConta;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ContaRequest {

    private String usuarioId;
    private TipoConta tipoConta;

}
