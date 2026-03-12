package com.projeto.devjr.projetodevjr.services;

import com.projeto.devjr.projetodevjr.api.request.UserRequest;
import com.projeto.devjr.projetodevjr.api.response.UserResponse;
import com.projeto.devjr.projetodevjr.exception.NotFoundException;
import com.projeto.devjr.projetodevjr.mapper.UserMapper;
import com.projeto.devjr.projetodevjr.model.UserEntity;
import com.projeto.devjr.projetodevjr.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }
    public List<UserResponse> getUsers(){
        log.info("Buscando todos os usuários");
          List<UserEntity> users = userRepository.findAll();
          if(users.isEmpty()){
              throw new NotFoundException("Nenhum usuário encontrado");
          }
          return users.stream()
                  .map(UserMapper::toUserResponse)
                  .collect(Collectors.toList());
    }

    public UserResponse userById(String id) {
        log.info("Buscando usuário por Id: [{}] ", id);
        UserEntity user = userRepository.findById(id).orElseThrow(() -> new NotFoundException(id));
        return UserMapper.toUserResponse(user);
    }

    public UserResponse createUser(UserRequest userRequest){
        log.info("Iniciando a criação da usuário.");
        UserEntity user = UserMapper.toEntity(userRequest);
        userRepository.save(user);
        log.info("Usuário [{}] criado com sucesso.", userRequest);
        return UserMapper.toUserResponse(user);
    }

    public void userDelete(String id) {
        log.info("Iniciando busca de usuário para excluir");
        UserEntity user = userRepository.findById(id).orElseThrow(() -> new NotFoundException(id));
        userRepository.delete(user);
        log.info("Usuário do id [{}] excluida com sucesso", id);
    }

    public UserResponse updateUser(UserRequest userRequest, String id){
        log.info("Iniciando atualização do usuário [{}] ", userRequest.getName());
        UserEntity user = userRepository.findById(id).orElseThrow(() -> new NotFoundException(id));
        user.setName(userRequest.getName());
        user.setEmail(userRequest.getEmail());
        user.setPhone(userRequest.getPhone());
        user.setCpf(userRequest.getCpf());
        user.setBirthDate(userRequest.getBirthDate());
        user.setGender(userRequest.getGender());
        UserEntity savedUser = userRepository.save(user);
        log.info("Atualização do usuário [{}] realizado com sucesso ", userRequest.getName());
        return UserMapper.toUserResponse(savedUser);
    }
}



