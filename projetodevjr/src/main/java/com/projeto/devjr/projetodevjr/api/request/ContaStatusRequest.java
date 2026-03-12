package com.projeto.devjr.projetodevjr.api.request;

import com.projeto.devjr.projetodevjr.enums.StatusConta;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContaStatusRequest {
    private StatusConta statusConta;
}
