package com.projeto.devjr.projetodevjr.repository;

import com.projeto.devjr.projetodevjr.model.ContaEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContaRepository extends MongoRepository<ContaEntity, String> {

    List<ContaEntity> findContaEntityByUsuarioId(String usuarioId);

    ContaEntity findContaEntityByNumeroConta(String numeroConta);
}
