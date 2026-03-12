package com.projeto.devjr.projetodevjr.UserControllerTest;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.projeto.devjr.projetodevjr.api.UserController;
import com.projeto.devjr.projetodevjr.api.request.UserRequest;
import com.projeto.devjr.projetodevjr.api.response.UserResponse;

import com.projeto.devjr.projetodevjr.services.UserService;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UserController.class)
public class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserService usersService;

    @Autowired
    private ObjectMapper objectMapper;


    @Test
    void getUsers_ShouldReturnListOfUsers() throws Exception{
        List<UserResponse> users = Arrays.asList(
                new UserResponse("1", "João Silva"
                        , "joao@email.com"
                        , "(19) 99999-2020"
                        , "12345678901"
                        , "MASCULINO"
                        , LocalDate.of(1990, 5, 15)
                ),
                new UserResponse("2", "Maria Sousa"
                        , "maria@email.com"
                        , "(19) 99999-1010"
                        , "12345678901"
                        , "FEMININO"
                        , LocalDate.of(1999, 7, 20)
                )
        );
        when(usersService.getUsers()).thenReturn(users);

        mockMvc.perform(get("/api/users"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value("1"))
                .andExpect(jsonPath("$[0].name").value("João Silva"))
                .andExpect(jsonPath("$[0].email").value("joao@email.com"))
                .andExpect(jsonPath("$[1].id").value("2"))
                .andExpect(jsonPath("$[1].name").value("Maria Sousa"))
                .andExpect(jsonPath("$[1].email").value("maria@email.com"));

        verify(usersService).getUsers();

    }
    @Test
    void getUsers_ShouldReturnEmptyList_WhenNoUsers() throws Exception{
        when(usersService.getUsers()).thenReturn(Arrays.asList());

        mockMvc.perform(get("/api/users"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(0));

        verify(usersService).getUsers();
    }
    @Test
    void getUserById_ShouldReturnUser_WhenUserExists() throws Exception{
        String userId = "1";
        UserResponse user = new UserResponse();
        user.setId(userId);
        user.setName("Joao Silva");
        user.setEmail("joaosilva@gmail.com");
        user.setCpf("345.678.901-20");
        user.setPhone("(19) 99999-2020)");
        user.setBirthDate(LocalDate.of(1990, 5, 15));
        user.setGender("MASCULINO");

        when(usersService.userById(userId)).thenReturn(user);
        mockMvc.perform(get("/api/users/{id}", userId))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(userId))
                .andExpect(jsonPath("$.name").value("Joao Silva"))
                .andExpect(jsonPath("$.email").value("joaosilva@gmail.com"))
                .andExpect(jsonPath("$.cpf").value("345.678.901-20"))
                .andExpect(jsonPath("$.phone").value("(19) 99999-2020)"))
                .andExpect(jsonPath("$.birthDate").value("15-05-1990"))
                .andExpect(jsonPath("$.gender").value("MASCULINO"));

        verify(usersService).userById(userId);

    }

    @Test
    void getUserById_ShouldReturnNotFound_WhenUserNotExists() throws Exception {
        String userId = "999";

        when(usersService.userById(userId)).thenThrow(new RuntimeException("User not found"));

        mockMvc.perform(get("/api/users/{id}", userId))
                .andExpect(status().isInternalServerError());

        verify(usersService).userById(userId);
    }

    @Test
    void createUser_ShouldReturnCreatedUser_WhenValidData() throws Exception {
        UserRequest userRequest = new UserRequest();
        userRequest.setName("Carlos Silva");
        userRequest.setEmail("carlos@email.com");
        userRequest.setCpf("765.400.460-57");
        userRequest.setPhone("(11) 98765-4321");
        userRequest.setBirthDate(LocalDate.of(1985, 3, 10));
        userRequest.setGender("MASCULINO");

        UserResponse userResponse = new UserResponse();
        userResponse.setId("3");
        userResponse.setName("Carlos Silva");
        userResponse.setEmail("carlos@email.com");
        userResponse.setCpf("765.400.460-57");
        userResponse.setPhone("(11) 98765-4321");
        userResponse.setBirthDate(LocalDate.of(1985, 3, 10));
        userResponse.setGender("MASCULINO");

        when(usersService.createUser(any(UserRequest.class))).thenReturn(userResponse);

        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(userRequest)))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value("3"))
                .andExpect(jsonPath("$.name").value("Carlos Silva"))
                .andExpect(jsonPath("$.email").value("carlos@email.com"))
                .andExpect(jsonPath("$.cpf").value("765.400.460-57"))
                .andExpect(jsonPath("$.phone").value("(11) 98765-4321"))
                .andExpect(jsonPath("$.birthDate").value("10-03-1985"))
                .andExpect(jsonPath("$.gender").value("MASCULINO"));

        verify(usersService).createUser(any(UserRequest.class));
    }

    @Test
    void createUser_ShouldReturnBadRequest_WhenInvalidData() throws Exception {
        UserRequest userRequest = new UserRequest();
        userRequest.setName("");
        userRequest.setEmail("email-invalido");
        userRequest.setCpf("");

        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(userRequest)))
                .andExpect(status().isBadRequest());

        verify(usersService, never()).createUser(any(UserRequest.class));
    }

    @Test
    void updateUser_ShouldReturnUpdatedUser_WhenValidData() throws Exception {
        String userId = "1";
        UserRequest userRequest = new UserRequest();
        userRequest.setName("João Silva Atualizado");
        userRequest.setEmail("joao.atualizado@email.com");
        userRequest.setCpf("544.437.850-78");
        userRequest.setPhone("(11) 98765-4321");
        userRequest.setBirthDate(LocalDate.of(1985, 3, 10));
        userRequest.setGender("MASCULINO");

        UserResponse userResponse = new UserResponse();
        userResponse.setId(userId);
        userResponse.setName("João Silva Atualizado");
        userResponse.setEmail("joao.atualizado@email.com");
        userResponse.setCpf("544.437.850-78");
        userResponse.setPhone("(11) 98765-4321");
        userResponse.setBirthDate(LocalDate.of(1985, 3, 10));
        userResponse.setGender("MASCULINO");

        when(usersService.updateUser(any(UserRequest.class), eq(userId))).thenReturn(userResponse);

        mockMvc.perform(put("/api/users/{id}", userId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(userRequest)))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(userId))
                .andExpect(jsonPath("$.name").value("João Silva Atualizado"))
                .andExpect(jsonPath("$.email").value("joao.atualizado@email.com"));

        verify(usersService).updateUser(any(UserRequest.class), eq(userId));
    }

    @Test
    void updateUser_ShouldReturnInternalServerError_WhenUserNotExists() throws Exception {
        String userId = "999";
        UserRequest userRequest = new UserRequest();
        userRequest.setName("João Silva");
        userRequest.setEmail("joao@email.com");
        userRequest.setCpf("544.437.850-78");
        userRequest.setPhone("(11) 98765-4321");
        userRequest.setBirthDate(LocalDate.of(1985, 3, 10));
        userRequest.setGender("MASCULINO");

        when(usersService.updateUser(any(UserRequest.class), eq(userId)))
                .thenThrow(new RuntimeException("User not found"));

        mockMvc.perform(put("/api/users/{id}", userId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(userRequest)))
                .andExpect(status().isInternalServerError());

        verify(usersService).updateUser(any(UserRequest.class), eq(userId));
    }

    @Test
    void updateUser_ShouldReturnBadRequest_WhenInvalidData() throws Exception {
        String userId = "1";
        UserRequest userRequest = new UserRequest();
        userRequest.setName("");
        userRequest.setEmail("email-invalido");

        mockMvc.perform(put("/api/users/{id}", userId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(userRequest)))
                .andExpect(status().isBadRequest());

        verify(usersService, never()).updateUser(any(UserRequest.class), eq(userId));
    }

    @Test
    void deleteUser_ShouldReturnNoContent_WhenUserExists() throws Exception {
        String userId = "1";

        doNothing().when(usersService).userDelete(userId);

        mockMvc.perform(delete("/api/users/{id}", userId))
                .andExpect(status().isNoContent());

        verify(usersService).userDelete(userId);
    }

    @Test
    void deleteUser_ShouldReturnInternalServerError_WhenUserNotExists() throws Exception {
        String userId = "999";

        doThrow(new RuntimeException("User not found"))
                .when(usersService).userDelete(userId);

        mockMvc.perform(delete("/api/users/{id}", userId))
                .andExpect(status().isInternalServerError());

        verify(usersService).userDelete(userId);
    }

    @Test
    void deleteUser_ShouldReturnNoContent_WhenUserDeleted() throws Exception {
        String userId = "1";

        doNothing().when(usersService).userDelete(userId);

        mockMvc.perform(delete("/api/users/{id}", userId))
                .andExpect(status().isNoContent())
                .andExpect(content().string(""));

        verify(usersService).userDelete(userId);
    }


















}
