package com.projeto.devjr.projetodevjr.repository;

import com.projeto.devjr.projetodevjr.model.UserEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends MongoRepository<UserEntity, String> {

}
