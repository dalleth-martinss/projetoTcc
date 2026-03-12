package com.projeto.devjr.projetodevjr.api;

import com.projeto.devjr.projetodevjr.api.request.ContaRequest;
import com.projeto.devjr.projetodevjr.api.request.ContaStatusRequest;
import com.projeto.devjr.projetodevjr.api.response.ContaResponse;
import com.projeto.devjr.projetodevjr.services.ContaService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("api/contas")
public class ContaController {
    private final ContaService contaService;


    public ContaController(ContaService contaService) {
        this.contaService = contaService;
    }

    @GetMapping
    public ResponseEntity<List<ContaResponse>> getAllContas(){
        List<ContaResponse> response = contaService.getAllContas();

        log.info("Requisição recebida,  busca por todas as contas");

        return ResponseEntity.ok(response);
    }
    @GetMapping("/{id}")
    public ResponseEntity<ContaResponse> getContaById(@PathVariable String id){

        log.info("Requisição recebida para buscar a conta por Id: [{}] ", id);

        ContaResponse response = contaService.getDadosGeraisContasByConta(id);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<ContaResponse> createConta(@RequestBody ContaRequest contaRequest ){

        log.info("Requisição recebida para criação da conta");

        ContaResponse response = contaService.createConta(contaRequest);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteConta(@PathVariable String id){

        log.info("Requisição recebida para excluir a conta [{}] ", id);

        contaService.deleteConta(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ContaResponse> updateStatusConta(@RequestBody ContaStatusRequest contaStatusRequest
                                                          , @PathVariable String id){

        log.info("Requisição recebida para atualizar status da conta [{}]", id);

        ContaResponse response = contaService.updateStatusConta(contaStatusRequest, id);
        return ResponseEntity.ok(response);

    }

}
