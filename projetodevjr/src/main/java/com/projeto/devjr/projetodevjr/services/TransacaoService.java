package com.projeto.devjr.projetodevjr.services;

import com.projeto.devjr.projetodevjr.api.request.TransacaoRequest;
import com.projeto.devjr.projetodevjr.api.request.TransferenciaRequest;
import com.projeto.devjr.projetodevjr.api.response.SaldoResponse;
import com.projeto.devjr.projetodevjr.api.response.TransacaoResponse;
import com.projeto.devjr.projetodevjr.api.response.TransferenciaResponse;
import com.projeto.devjr.projetodevjr.enums.TipoOperacao;
import com.projeto.devjr.projetodevjr.enums.TipoTransacao;
import com.projeto.devjr.projetodevjr.exception.BalanceInvalidException;
import com.projeto.devjr.projetodevjr.exception.LimitDailyForDepositException;
import com.projeto.devjr.projetodevjr.exception.LimitDailyForWithdrawException;
import com.projeto.devjr.projetodevjr.exception.ValueInvalidException;
import com.projeto.devjr.projetodevjr.mapper.TransacaoMapper;
import com.projeto.devjr.projetodevjr.model.ContaEntity;
import com.projeto.devjr.projetodevjr.model.TransacaoEntity;
import com.projeto.devjr.projetodevjr.repository.TransacaoRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@Slf4j
public class TransacaoService {

    private static final BigDecimal LIMITE_DIARIO_DEPOSITO = new BigDecimal("20000.00");
    private static final BigDecimal LIMITE_DIARIO_SAQUE = new BigDecimal("5000.00");


    private final TransacaoRepository transacaoRepository;
    private final ContaService contaService;
    private final SaldoService saldoService;

    public TransacaoService(TransacaoRepository transacaoRepository, ContaService contaService, SaldoService saldoService) {
        this.transacaoRepository = transacaoRepository;
        this.contaService = contaService;
        this.saldoService = saldoService;
    }

    public List<TransacaoResponse> buscarTodasAsTransacoesDaConta(TransacaoRequest transacaoRequest) {

        log.info("Iniciando busca de todas as transações");

        ContaEntity conta = contaService.getContaByNumeroConta(transacaoRequest.getConta());

        List<TransacaoEntity> transacoes = transacaoRepository.findByContaId(conta.getId());

        log.info("Busca de todas as transações realizada com sucesso [{}] ", transacaoRequest);

        return transacoes.stream()
                .map(transacao -> TransacaoMapper.toTransacaoResponse(transacao, conta.getNumeroConta()))
                .collect(Collectors.toList());
    }

    public TransacaoResponse realizarDeposito(TransacaoRequest transacaoRequest) {

        log.info("Iniciando depósito para a conta: [{}]", transacaoRequest.getConta());

        verificaSeValorValido(transacaoRequest);

        ContaEntity conta = contaService.buscarContaValida(transacaoRequest.getConta());

        List<TransacaoEntity> transacoes = transacaoRepository.findTransacaoEntityByTipoTransacaoAndContaId(TipoTransacao.DEPOSITO, conta.getId());

        BigDecimal saldoDepositadoHoje = saldoTotalDepositadoHoje(transacoes);

        BigDecimal novoTotalDepositado = saldoDepositadoHoje.add(transacaoRequest.getValorTransacao());

        verificaLimiteDiarioParaDeposito(novoTotalDepositado);

        TransacaoEntity transacao = processarCredito(transacaoRequest, conta, TipoTransacao.DEPOSITO);

        log.info("Deposito realizado com sucesso na conta: [{}]", transacaoRequest.getConta());

        return TransacaoMapper.toTransacaoResponse(transacao, transacaoRequest.getConta());
    }

    private BigDecimal saldoTotalDepositadoHoje(List<TransacaoEntity> transacoes) {
        return obtemSaldoLimite(transacoes, TipoTransacao.DEPOSITO);
    }

    private void verificaLimiteDiarioParaDeposito(BigDecimal novoTotalDepositado) {

        if (novoTotalDepositado.compareTo(LIMITE_DIARIO_DEPOSITO) > 0) {
            throw new LimitDailyForDepositException(novoTotalDepositado);
        }
    }

    private TransacaoEntity processarCredito(TransacaoRequest transacaoRequest, ContaEntity conta, TipoTransacao tipoTransacao) {
        TransacaoEntity transacao = salvarTransacao(transacaoRequest, conta, TipoOperacao.CREDITO, tipoTransacao);
        return transacao;
    }

    private TransacaoEntity salvarTransacao(TransacaoRequest transacaoRequest, ContaEntity conta, TipoOperacao tipoOperacao, TipoTransacao tipoTransacao) {
        TransacaoEntity transacao = TransacaoMapper.mapToTransacaoEntity(transacaoRequest, conta, tipoOperacao, tipoTransacao);
        transacaoRepository.save(transacao);
        return transacao;
    }

    private void verificaSeValorValido(TransacaoRequest transacaoRequest) {
        if (transacaoRequest.getValorTransacao().compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValueInvalidException(transacaoRequest.getValorTransacao());
        }
    }

    public TransacaoResponse realizarSaque(TransacaoRequest transacaoRequest) {

        log.info("Iniciando saque da conta: [{}]", transacaoRequest.getConta());

        verificaSeValorValido(transacaoRequest);

        ContaEntity conta = contaService.buscarContaValida(transacaoRequest.getConta());

        SaldoResponse saldoResponse = saldoService.buscarSaldoAtual(transacaoRequest.getConta());

        verificaSaldoSuficiente(saldoResponse);

        List<TransacaoEntity> transacoes = transacaoRepository.findTransacaoEntityByTipoTransacaoAndContaId(TipoTransacao.SAQUE, conta.getId());

        BigDecimal saldoSacadoHoje = saldoTotalSacadoHoje(transacoes);

        BigDecimal novoTotalSacado = saldoSacadoHoje.add(transacaoRequest.getValorTransacao());

        verificaLimiteDiarioParaSaque(novoTotalSacado);

        TransacaoEntity transacao = processarDebito(transacaoRequest, conta, TipoTransacao.SAQUE);

        log.info("Saque da conta [{}] realizado com sucesso", transacaoRequest.getConta());

        return TransacaoMapper.toTransacaoResponse(transacao, transacaoRequest.getConta());
    }

    private void verificaLimiteDiarioParaSaque(BigDecimal novoTotalSacado) {
        if (novoTotalSacado.compareTo(LIMITE_DIARIO_SAQUE) > 0) {
            throw new LimitDailyForWithdrawException(novoTotalSacado);
        }
    }

    BigDecimal saldoTotalSacadoHoje(List<TransacaoEntity> transacoes) {
        return obtemSaldoLimite(transacoes, TipoTransacao.SAQUE);
    }

    private BigDecimal obtemSaldoLimite(List<TransacaoEntity> transacoes, TipoTransacao tipoTransacao) {
        return transacoes.stream()
                .filter(transacao -> tipoTransacao.equals(transacao.getTipoTransacao()))
                .filter(transacao -> transacao.getDataTransacao().toLocalDate().equals(LocalDate.now()))
                .map(TransacaoEntity::getValorTransacao)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private TransacaoEntity processarDebito(TransacaoRequest transacaoRequest, ContaEntity conta, TipoTransacao tipoTransacao) {
        TransacaoEntity transacao = salvarTransacao(transacaoRequest, conta, TipoOperacao.DEBITO, tipoTransacao);
        return transacao;
    }

    private static void verificaSaldoSuficiente(SaldoResponse saldoResponse) {
        if (saldoResponse.getSaldo() == null || saldoResponse.getSaldo().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BalanceInvalidException(saldoResponse.getSaldo(), BigDecimal.ZERO);
        }
    }

    @Transactional
    public TransferenciaResponse realizarTransferencia(TransferenciaRequest transferenciaRequest) {

        log.info("Iniciando transferência entre contas contaOrigem [{}] e contaDestino [{}] ", transferenciaRequest.getConta(), transferenciaRequest.getContaDestino());

        verificaSeValorValido(transferenciaRequest);

        ContaEntity contaOrigem = contaService.buscarContaValida(transferenciaRequest.getConta());

        SaldoResponse saldoResponse = saldoService.buscarSaldoAtual(transferenciaRequest.getConta());

        verificaSaldoSuficiente(saldoResponse);

        ContaEntity contaDestino = contaService.buscarContaValida(transferenciaRequest.getContaDestino());

        TransacaoEntity transacaoDebito = processarDebito(transferenciaRequest, contaOrigem, TipoTransacao.TRANSFERENCIA);

        TransacaoEntity transacaoCredito = processarCredito(transferenciaRequest, contaDestino, TipoTransacao.TRANSFERENCIA);

        log.info("Transferência entre contas contaOrigem [{}] e contaDestino [{}] realizada com sucesso. ", transferenciaRequest.getConta(), transferenciaRequest.getContaDestino());

        return TransacaoMapper.mapToTransfenciaResponse(transacaoDebito, transacaoCredito, transferenciaRequest.getConta(), transferenciaRequest.getContaDestino());
    }

}
