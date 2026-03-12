package com.projeto.devjr.projetodevjr.services;

import com.projeto.devjr.projetodevjr.api.request.UserRequest;
import com.projeto.devjr.projetodevjr.api.response.UserResponse;
import com.projeto.devjr.projetodevjr.model.UserEntity;
import com.projeto.devjr.projetodevjr.repository.UserRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {
    @Mock
    private UserRepository userRepository;
    @InjectMocks
    private UserService userService;

    private UserEntity user1;
    private UserEntity user2;
    private List<UserEntity> usersLista;

    @BeforeEach
    void setUp(){
        user1 = UserEntity.builder()
                .id("1")
                .name("Joao")
                .email("joao@gmail.com")
                .phone("(19) 99123-1234)")
                .cpf("123.123.123-12")
                .birthDate(LocalDate.of(1999, 12, 12))
                .gender("MASCULINO")
                .build();

        user2 = UserEntity.builder()
                .id("2")
                .name("Maria")
                .email("maria@gmail.com")
                .phone("(19) 93839-1010)")
                .cpf("123.123.123-12")
                .birthDate(LocalDate.of(1999, 12, 12))
                .gender("FEMININO")
                .build();
        usersLista = Arrays.asList(user1, user2);
    }

    @Test
    void shouldReturnUserResponseListWhenUserExist(){

        when(userRepository.findAll()).thenReturn(usersLista);

        List<UserResponse> users = userService.getUsers();

        Assertions.assertEquals(2, users.size());
        Assertions.assertEquals("Joao", users.get(0).getName());
        Assertions.assertEquals("Maria", users.get(1).getName());
        Assertions.assertNotNull(users.get(0).getId());
        Assertions.assertNotNull(users.get(1).getId());

        verify(userRepository, times(1)).findAll();

    }
    @Test
    void shouldCreateUserWhenUserNotExist(){
        UserRequest userRequest = UserRequest.builder()
                .name("Joao")
                .email("joaojoao@gmail.com")
                .phone("(19) 99123-2020)")
                .cpf("550.951.280-63")
                .birthDate(LocalDate.of(1999, 12, 12))
                .gender("MASCULINO")
                .build();

        when(userRepository.save(any(UserEntity.class))).thenReturn(user1);

        UserResponse userResponse = userService.createUser(userRequest);

        Assertions.assertNull(userResponse.getId());
        Assertions.assertNotNull(userResponse);
        Assertions.assertEquals("Joao", userResponse.getName());
        Assertions.assertEquals("joaojoao@gmail.com", userResponse.getEmail());
        Assertions.assertEquals("(19) 99123-2020)", userResponse.getPhone());
        Assertions.assertEquals("550.951.280-63", userResponse.getCpf());
        Assertions.assertEquals("1999-12-12", userResponse.getBirthDate().toString());
        Assertions.assertEquals("MASCULINO", userResponse.getGender());

       verify(userRepository, times(1)).save(any(UserEntity.class));

    }
    @Test
    void shouldUserByIdWhenUserExist(){
        when(userRepository.findById("1")).thenReturn(java.util.Optional.of(user1));

        UserResponse result = userService.userById("1");

        Assertions.assertNotNull(result);
        Assertions.assertEquals("1", result.getId());
        Assertions.assertEquals("Joao", result.getName());
        Assertions.assertEquals("joao@gmail.com", result.getEmail());
        Assertions.assertEquals("(19) 99123-1234)", result.getPhone());
        Assertions.assertEquals("123.123.123-12", result.getCpf());
        Assertions.assertEquals("1999-12-12", result.getBirthDate().toString());
        Assertions.assertEquals("MASCULINO", result.getGender());

        verify(userRepository, times(1)).findById("1");
    }
    @Test
    void shouldDeleteUserWhenUserExist(){

        when(userRepository.findById("1")).thenReturn(Optional.of(user1));

        userService.userDelete("1");

        verify(userRepository, times(1)).findById("1");
        verify(userRepository, times(1)).delete(user1);

    }
    @Test
    void shouldThrowExceptionWhenDeleteUserNotFound(){

        when(userRepository.findById("999")).thenReturn(java.util.Optional.empty());

        Assertions.assertThrows(RuntimeException.class, () -> {
            userService.userDelete("999");
        });

        verify(userRepository, times(1)).findById("999");
        verify(userRepository, times(0)).deleteById("999");
    }

    @Test
    void shouldUpdateUserWhenUserExist(){

        UserRequest userRequest = UserRequest.builder()
                .name("Joao Silva")
                .email("joao.silva@gmail.com")
                .phone("(19) 99999-9999")
                .cpf("987.654.321-00")
                .birthDate(LocalDate.of(1995, 5, 15))
                .gender("MASCULINO")
                .build();

        UserEntity updatedUser = UserEntity.builder()
                .id("1")
                .name("Joao Silva")
                .email("joao.silva@gmail.com")
                .phone("(19) 99999-9999")
                .cpf("987.654.321-00")
                .birthDate(LocalDate.of(1995, 5, 15))
                .gender("MASCULINO")
                .build();

        when(userRepository.findById("1")).thenReturn(Optional.of(user1));
        when(userRepository.save(any(UserEntity.class))).thenReturn(updatedUser);


        UserResponse result = userService.updateUser(userRequest, "1");


        Assertions.assertNotNull(result);
        Assertions.assertEquals("1", result.getId());
        Assertions.assertEquals("Joao Silva", result.getName());
        Assertions.assertEquals("joao.silva@gmail.com", result.getEmail());
        Assertions.assertEquals("(19) 99999-9999", result.getPhone());
        Assertions.assertEquals("987.654.321-00", result.getCpf());
        Assertions.assertEquals("1995-05-15", result.getBirthDate().toString());
        Assertions.assertEquals("MASCULINO", result.getGender());

        verify(userRepository, times(1)).findById("1");
        verify(userRepository, times(1)).save(any(UserEntity.class));
    }

    @Test
    void shouldThrowExceptionWhenUpdateUserNotFound(){

        UserRequest userRequest = UserRequest.builder()
                .name("Joao Silva")
                .email("joao.silva@gmail.com")
                .phone("(19) 99999-9999")
                .cpf("987.654.321-00")
                .birthDate(LocalDate.of(1995, 5, 15))
                .gender("MASCULINO")
                .build();

        when(userRepository.findById("999")).thenReturn(Optional.empty());


        Assertions.assertThrows(RuntimeException.class, () -> {
                userService.updateUser(userRequest, "999");
        });

        verify(userRepository, times(1)).findById("999");
        verify(userRepository, times(0)).save(any(UserEntity.class));
    }
}
