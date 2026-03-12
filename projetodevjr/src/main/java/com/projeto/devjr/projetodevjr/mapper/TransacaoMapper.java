package com.projeto.devjr.projetodevjr.mapper;

import com.projeto.devjr.projetodevjr.api.request.TransacaoRequest;
import com.projeto.devjr.projetodevjr.api.response.TransacaoResponse;
import com.projeto.devjr.projetodevjr.api.response.TransferenciaResponse;
import com.projeto.devjr.projetodevjr.enums.TipoOperacao;
import com.projeto.devjr.projetodevjr.enums.TipoTransacao;
import com.projeto.devjr.projetodevjr.model.ContaEntity;
import com.projeto.devjr.projetodevjr.model.TransacaoEntity;

import java.time.LocalDateTime;

public class TransacaoMapper {

    public static TransacaoResponse toTransacaoResponse(TransacaoEntity transacaoEntity, String conta) {
        return TransacaoResponse.builder()
                .id(transacaoEntity.getId())
                .tipoTransacao(transacaoEntity.getTipoTransacao())
                .valorTransacao(transacaoEntity.getValorTransacao())
                .dataTransacao(transacaoEntity.getDataTransacao())
                .descricaoTransacao(transacaoEntity.getDescricaoTransacao())
                .conta(conta)
                .build();
    }

    public static TransacaoEntity mapToTransacaoEntity(TransacaoRequest transacaoRequest, ContaEntity conta, TipoOperacao tipoOperacao, TipoTransacao tipoTransacao) {
        return TransacaoEntity.builder()
                .contaId(conta.getId())
                .tipoOperacao(tipoOperacao)
                .tipoTransacao(tipoTransacao)
                .valorTransacao(transacaoRequest.getValorTransacao())
                .descricaoTransacao(transacaoRequest.getDescricaoTransacao())
                .dataTransacao(LocalDateTime.now())
                .build();
    }

    public static TransferenciaResponse mapToTransfenciaResponse(TransacaoEntity transacaoEntity, TransacaoEntity transacaoDestino, String contaOrigem, String contaDestino) {
        return TransferenciaResponse.builder()
                .id(transacaoEntity.getId())
                .transacaoDestinoId(transacaoDestino.getId())
                .tipoTransacao(transacaoEntity.getTipoTransacao())
                .valorTransacao(transacaoEntity.getValorTransacao())
                .dataTransacao(transacaoEntity.getDataTransacao())
                .descricaoTransacao(transacaoEntity.getDescricaoTransacao())
                .conta(contaOrigem)
                .numeroContaDestino(contaDestino)
                .build();
    }
}
