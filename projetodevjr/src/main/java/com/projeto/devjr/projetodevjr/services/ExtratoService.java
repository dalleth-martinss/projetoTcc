package com.projeto.devjr.projetodevjr.services;

import com.projeto.devjr.projetodevjr.api.request.ExtratoCriteriaRequest;
import com.projeto.devjr.projetodevjr.api.response.ExtratoResponse;
import com.projeto.devjr.projetodevjr.api.response.SaldoResponse;
import com.projeto.devjr.projetodevjr.api.response.TransacaoResponse;
import com.projeto.devjr.projetodevjr.mapper.ExtratoMapper;
import com.projeto.devjr.projetodevjr.model.ContaEntity;
import com.projeto.devjr.projetodevjr.model.TransacaoEntity;
import com.projeto.devjr.projetodevjr.repository.TransacaoRepositoryCustom;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
@Slf4j
public class ExtratoService {

    private final TransacaoRepositoryCustom transacaoRepositoryCustom;
    private final ContaService contaService;
    private final SaldoService saldoService;

    public ExtratoService(TransacaoRepositoryCustom transacaoRepositoryCustom, ContaService contaService, SaldoService saldoService) {
        this.transacaoRepositoryCustom = transacaoRepositoryCustom;
        this.contaService = contaService;
        this.saldoService = saldoService;
    }

    public ExtratoResponse buscarExtrato(ExtratoCriteriaRequest extratoCriteriaRequest) {
        log.info("Iniciando busca de extrato para conta [{}]", extratoCriteriaRequest.getNumeroConta());

        ContaEntity conta = contaService.getContaByNumeroConta(extratoCriteriaRequest.getNumeroConta());

        List<TransacaoEntity> transacoes = transacaoRepositoryCustom.findByCriteria(conta.getId(), extratoCriteriaRequest);

        SaldoResponse saldo = saldoService.buscarSaldoAtual(extratoCriteriaRequest.getNumeroConta());

        log.info("Encontradas [{}] transações para conta [{}]", transacoes.size(), extratoCriteriaRequest.getNumeroConta());

        List<TransacaoResponse> transacoesResponse = transacoes.stream()
                .map(ExtratoMapper::toTransacaoResponse)
                .collect(Collectors.toList());


        ExtratoResponse extratoResponse = ExtratoMapper.toExtratoResponse(transacoesResponse, saldo);


        log.info("Extrato gerado com sucesso para conta [{}] com [{}] transações",
                extratoCriteriaRequest.getNumeroConta(), transacoesResponse.size());

        return extratoResponse;
    }

}

