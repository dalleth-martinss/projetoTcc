package com.projeto.devjr.projetodevjr.api;

import com.projeto.devjr.projetodevjr.api.request.TransacaoRequest;
import com.projeto.devjr.projetodevjr.api.request.TransferenciaRequest;
import com.projeto.devjr.projetodevjr.api.response.TransacaoResponse;
import com.projeto.devjr.projetodevjr.api.response.TransferenciaResponse;
import com.projeto.devjr.projetodevjr.services.TransacaoService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@RequestMapping("api/transacoes")
public class TransacaoController {

    private final TransacaoService transacaoService;

    public TransacaoController(TransacaoService transacaoService) {
        this.transacaoService = transacaoService;
    }
    @GetMapping
    public ResponseEntity<List<TransacaoResponse>> buscarTodasAsTransacoesConta(@RequestBody TransacaoRequest transacaoRequest){

        log.info("Recebida requisição para buscar todas as transações");

        List<TransacaoResponse> response = transacaoService.buscarTodasAsTransacoesDaConta(transacaoRequest);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/depositar")
    public ResponseEntity<TransacaoResponse> depositar(@RequestBody TransacaoRequest transacaoRequest) {

        log.info("Recebida requisição de deposito: {} ", transacaoRequest);

        TransacaoResponse response = transacaoService.realizarDeposito(transacaoRequest);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/sacar")
    public ResponseEntity<TransacaoResponse> sacar(@RequestBody TransacaoRequest transacaoRequest) {

        log.info("Recebida requisição de saque da conta : {} ", transacaoRequest.getConta());

        TransacaoResponse response = transacaoService.realizarSaque(transacaoRequest);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/transferir")
    public ResponseEntity<TransacaoResponse> transferir(@RequestBody @Valid TransferenciaRequest transferenciaRequest) {

        log.info("Recebida requisição de transferência entre contas, conta origem {} e conta destino {} ", transferenciaRequest.getConta(), transferenciaRequest.getContaDestino());

        TransferenciaResponse response = transacaoService.realizarTransferencia(transferenciaRequest);
        return ResponseEntity.ok(response);
    }

}
