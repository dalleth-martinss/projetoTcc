package com.projeto.devjr.projetodevjr.mapper;

import com.projeto.devjr.projetodevjr.api.response.ExtratoResponse;
import com.projeto.devjr.projetodevjr.api.response.SaldoResponse;
import com.projeto.devjr.projetodevjr.api.response.TransacaoResponse;
import com.projeto.devjr.projetodevjr.model.TransacaoEntity;

import java.util.List;

public class ExtratoMapper {

    public static TransacaoResponse toTransacaoResponse(TransacaoEntity transacao) {
        return TransacaoResponse.builder()
                .id(transacao.getId())
                .tipoTransacao(transacao.getTipoTransacao())
                .valorTransacao(transacao.getValorTransacao())
                .dataTransacao(transacao.getDataTransacao())
                .descricaoTransacao(transacao.getDescricaoTransacao())
                .build();
    }

    public static ExtratoResponse toExtratoResponse(List<TransacaoResponse> transacoes, SaldoResponse saldo) {
        return ExtratoResponse.builder()
                .transacoes(transacoes)
                .saldo(saldo.getSaldo())
                .build();
    }
}


