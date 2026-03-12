package com.projeto.devjr.projetodevjr.api;

import com.projeto.devjr.projetodevjr.api.request.UserRequest;
import com.projeto.devjr.projetodevjr.api.response.UserResponse;
import com.projeto.devjr.projetodevjr.services.UserService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@Slf4j
@RequestMapping("api/users")
public class UserController {
    private final UserService usersService;


    public UserController(UserService usersService){
        this.usersService = usersService;
    }

    @GetMapping
    public ResponseEntity<List<UserResponse>> getUsers(){

        log.info("Recebida requisição para buscar todas os usuários ");

        List<UserResponse> users = usersService.getUsers();
        return ResponseEntity.ok(users);
    }
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable String id){

        log.info("Recebida requisição para buscar usuário por Id: [{}] ", id);

        UserResponse users = usersService.userById(id);
        return ResponseEntity.ok(users);
    }
    @PostMapping
    public ResponseEntity<UserResponse> createUser(@Valid @RequestBody UserRequest userRequest){

        log.info("Recebida requisição para a criação de usuário");

        UserResponse userResponse = usersService.createUser(userRequest);
        return ResponseEntity.ok(userResponse);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable String id){

        log.info("Recebida requisição para excluir o usuário [{}]", id);

        usersService.userDelete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(@Valid @RequestBody UserRequest userRequest,
                                                   @PathVariable String id ){

        log.info("Recebida requisição para atualizar usuário [{}]", userRequest.getName());

        UserResponse userResponse = usersService.updateUser(userRequest, id);
        return ResponseEntity.ok(userResponse);
    }
}
