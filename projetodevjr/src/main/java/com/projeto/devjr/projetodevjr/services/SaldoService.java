package com.projeto.devjr.projetodevjr.services;

import com.projeto.devjr.projetodevjr.api.response.SaldoResponse;

import com.projeto.devjr.projetodevjr.mapper.SaldoMapper;
import com.projeto.devjr.projetodevjr.model.ContaEntity;
import com.projeto.devjr.projetodevjr.repository.TransacaoRepositoryCustom;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Slf4j
@Service
public class SaldoService {
    private final TransacaoRepositoryCustom transacaoRepositoryCustom;
    private final ContaService contaService;

    public SaldoService(TransacaoRepositoryCustom transacaoRepositoryCustom, ContaService contaService ) {
        this.transacaoRepositoryCustom = transacaoRepositoryCustom;
        this.contaService = contaService;

    }

    public SaldoResponse buscarSaldoAtual(String numeroConta) {
        log.info("Buscando saldo atual para conta [{}]", numeroConta);

        ContaEntity conta = contaService.getContaByNumeroConta(numeroConta);

        var saldoAtual = transacaoRepositoryCustom.calcularSaldoAtual(conta.getId());

        log.info("Saldo calculado para conta [{}]: [{}]", numeroConta, saldoAtual);

        return SaldoMapper.toSaldoResponse(saldoAtual);
    }

}
