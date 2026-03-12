package com.projeto.devjr.projetodevjr.repository;

import com.projeto.devjr.projetodevjr.enums.TipoTransacao;
import com.projeto.devjr.projetodevjr.model.TransacaoEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransacaoRepository extends MongoRepository<TransacaoEntity, String>{

    List<TransacaoEntity> findTransacaoEntityByTipoTransacaoAndContaId(TipoTransacao tipoTransacao, String contaId);

    List<TransacaoEntity> findByContaId(String contaId);

}
