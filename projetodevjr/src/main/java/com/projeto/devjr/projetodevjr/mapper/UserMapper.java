package com.projeto.devjr.projetodevjr.mapper;

import com.projeto.devjr.projetodevjr.api.request.UserRequest;
import com.projeto.devjr.projetodevjr.api.response.UserResponse;
import com.projeto.devjr.projetodevjr.model.UserEntity;

public class UserMapper {

    public static UserResponse toUserResponse(UserEntity user) {
        return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .cpf(user.getCpf())
                .birthDate(user.getBirthDate())
                .gender(user.getGender())
                .build();
    }

    public static UserEntity toEntity(UserRequest userRequest) {
        return UserEntity.builder()
                .name(userRequest.getName())
                .email(userRequest.getEmail())
                .phone(userRequest.getPhone())
                .cpf(userRequest.getCpf())
                .birthDate(userRequest.getBirthDate())
                .gender(userRequest.getGender())
                .build();
    }
}
