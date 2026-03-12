package com.projeto.devjr.projetodevjr.api.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.br.CPF;
import org.springframework.data.mongodb.core.index.Indexed;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class UserRequest {

    @NotNull(message = "Nome é obrigatório")
    @Size(min = 3, max = 100, message = "Nome deve ter entre 3 e 100 caracteres")
    private String name;

    @Indexed(unique = true)
    @Email(message = "Email inválido ")
    @NotNull(message = "Email é obrigatório")
    private String email;

    @NotNull(message = "Numero de telefone obrigatório")
    @Pattern(
            regexp = "^\\([1-9]{2}\\) [2-9][0-9]{3,4}-[0-9]{4}$",
            message = "Telefone deve estar no formato (xx) xxxx-xxxx ou (xx) xxxxx-xxxx"
    )
    private String phone;

    @CPF
    @NotNull(message = "O CPF é obrigatório")
    private String cpf;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Past(message = "Data de nascimento deve ser no passado")
    @NotNull(message = "Data de nascimento obrigatório")
    private LocalDate birthDate;

    @Pattern(regexp = "^(MASCULINO|FEMININO|OUTRO)$", message = "Genero deve ser Masculino, Feminino ou OUTRO")
    @NotNull(message = "O gênero obrigatório")
    private String gender;
}
