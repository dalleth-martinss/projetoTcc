package com.projeto.devjr.projetodevjr.api;


import com.projeto.devjr.projetodevjr.api.request.ExtratoCriteriaRequest;
import com.projeto.devjr.projetodevjr.api.response.ExtratoResponse;
import com.projeto.devjr.projetodevjr.services.ExtratoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@Slf4j
@RequestMapping("/api/extratos")
public class ExtratoController {

    private final ExtratoService extratoService;

    public ExtratoController(ExtratoService extratoService) {
        this.extratoService = extratoService;
    }

    @GetMapping
    public ResponseEntity<ExtratoResponse> buscarExtrato(@ModelAttribute ExtratoCriteriaRequest extratoCriteriaRequest) {

        ExtratoResponse response = extratoService.buscarExtrato(extratoCriteriaRequest);

        log.info("Extrato buscado com sucesso para conta [{}]", extratoCriteriaRequest.getNumeroConta());

        return ResponseEntity.ok(response);
    }
}

