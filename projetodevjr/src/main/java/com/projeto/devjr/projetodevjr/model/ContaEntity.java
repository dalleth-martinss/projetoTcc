package com.projeto.devjr.projetodevjr.model;

import com.projeto.devjr.projetodevjr.enums.StatusConta;
import com.projeto.devjr.projetodevjr.enums.TipoConta;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document(collection = "contas")
public class ContaEntity {

    @Id
    private String id;
    private String usuarioId;
    private String agencia;
    private String numeroConta;
    private TipoConta tipoConta;
    private LocalDateTime dataCriacao;
    private StatusConta statusConta;

}
