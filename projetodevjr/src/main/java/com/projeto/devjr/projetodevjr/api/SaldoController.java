package com.projeto.devjr.projetodevjr.api;

import com.projeto.devjr.projetodevjr.api.response.SaldoResponse;
import com.projeto.devjr.projetodevjr.services.SaldoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@Slf4j
@RestController
@RequestMapping("api/contas")
public class SaldoController {

    private final SaldoService saldoService;

    public SaldoController(SaldoService saldoService) {
        this.saldoService = saldoService;
    }

    @GetMapping("/{numeroConta}/saldo")
    public ResponseEntity<SaldoResponse> buscarSaldoConta(@PathVariable String numeroConta) {
        log.info("Requisição recebida para buscar o saldo da conta [{}]", numeroConta);

        SaldoResponse saldoResponse = saldoService.buscarSaldoAtual(numeroConta);
        log.info("Saldo retornado com sucesso para conta [{}]", numeroConta);
        return ResponseEntity.ok(saldoResponse);

    }
}
