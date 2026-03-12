package com.projeto.devjr.projetodevjr.repository;

import com.projeto.devjr.projetodevjr.api.request.ExtratoCriteriaRequest;
import com.projeto.devjr.projetodevjr.enums.TipoTransacao;
import com.projeto.devjr.projetodevjr.model.ContaEntity;
import com.projeto.devjr.projetodevjr.model.TransacaoEntity;


import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;


public interface TransacaoRepositoryCustom {

    List<TransacaoEntity> findByCriteria(String contaId, ExtratoCriteriaRequest extratoCriteriaRequest);

    BigDecimal calcularSaldoAtual(String contaId);

     //BigDecimal calcularTotalTransacoesPorTipoEData(String contaId, TipoTransacao tipoTransacao, LocalDate data);

}
