package com.projeto.devjr.projetodevjr.model;

import com.projeto.devjr.projetodevjr.enums.TipoOperacao;
import com.projeto.devjr.projetodevjr.enums.TipoTransacao;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "transacoes")
public class TransacaoEntity {
    @Id
    private String id;
    private String contaId;
    private TipoTransacao tipoTransacao;
    private BigDecimal valorTransacao;
    private LocalDateTime dataTransacao;
    private String descricaoTransacao;
    private TipoOperacao tipoOperacao;
}
