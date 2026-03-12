package com.projeto.devjr.projetodevjr.mapper;

import com.projeto.devjr.projetodevjr.api.request.ContaRequest;
import com.projeto.devjr.projetodevjr.api.response.ContaResponse;
import com.projeto.devjr.projetodevjr.enums.StatusConta;
import com.projeto.devjr.projetodevjr.model.ContaEntity;
import com.projeto.devjr.projetodevjr.services.GeradorContaBancariaService;
import net.datafaker.Faker;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ContaMapper {

    private static final String DEFAULT_AGENCIA = "0001";
    private static final GeradorContaBancariaService geradorContaBancariaService = new GeradorContaBancariaService();

    public static ContaResponse toContaResponse(ContaEntity contaEntity){
        return ContaResponse.builder()
                .id(contaEntity.getId())
                .usuarioId(contaEntity.getUsuarioId())
                .agencia(contaEntity.getAgencia())
                .numeroConta(contaEntity.getNumeroConta())
                .tipoConta(contaEntity.getTipoConta())

                .statusConta(contaEntity.getStatusConta())
                .dataCriacao(contaEntity.getDataCriacao())
                .build();
    }
    public static ContaEntity toContaRequest(ContaRequest contaRequest){
        return ContaEntity.builder()
                .usuarioId(contaRequest.getUsuarioId())
                .agencia(DEFAULT_AGENCIA)
                .numeroConta(geradorContaBancariaService.gerarNumeroConta())
                .tipoConta(contaRequest.getTipoConta())
                .statusConta(StatusConta.ATIVA)
                .dataCriacao(LocalDateTime.now())
                .build();
    }
    public static ContaResponse toContaResponseOnly(ContaEntity conta){
        return ContaResponse.builder()
                .id(conta.getId())
                .usuarioId(conta.getUsuarioId())

                .build();
    }

}
