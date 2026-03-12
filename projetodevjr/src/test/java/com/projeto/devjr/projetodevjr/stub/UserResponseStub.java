package com.projeto.devjr.projetodevjr.stub;

import com.projeto.devjr.projetodevjr.api.response.UserResponse;

import java.time.LocalDate;


public class UserResponseStub {
    public static UserResponse criarUsuario(String id, String nome, String email, String phone, String cpf, String gender, LocalDate birthDate) {
        return UserResponse.builder()
                .id(id)
                .name(nome)
                .email(email)
                .phone(phone)
                .cpf(cpf)
                .birthDate(birthDate)
                .gender(gender)
                .build();
    }

    public static UserResponse criarUsuarioValido() {
        return UserResponse.builder()
                .id("1")
                .name("Joao Macedo Oliveira")
                .email("joaomacedooliveira@gmail.com")
                .phone("(19) 99123-9090)")
                .cpf("123.123.123-12")
                .birthDate(LocalDate.of(1999, 05, 12))
                .gender("MASCULINO")
                .build();

    }

    public static UserResponse criarUsuarioMenorIdade() {
        return UserResponse.builder()
                .id("1")
                .name("Joao Macedo Oliveira")
                .email("joaomacedooliveira@gmail.com")
                .phone("(19) 99123-9090)")
                .cpf("123.123.123-12")
                .birthDate(LocalDate.of(2008, 05, 12))
                .gender("MASCULINO")
                .build();
    }
}
