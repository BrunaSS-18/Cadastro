package com.cadastro.dto;

import com.cadastro.model.Role;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record ColaboradorRequestDTO(

    @NotBlank(message = "O nome é obrigatório")
    @Size(min = 6, message = "O nome deve ter mais de 5 caracteres")
    String name,

    @NotBlank(message = "O CPF é obrigatório")
    @Size(min = 11, max = 11, message = "O CPF deve ter 11 caracteres")
    String cpf,

    @NotBlank(message = "O email é obrigatório")
    @Email(message = "O formato do email está incorreto")
    String email,

    @NotNull(message = "A data de nascimento é obrigatório")
    LocalDate birthDate,

    @NotBlank(message = "O número de telefone é obrigatório")
    String phone,

    @NotBlank(message = "O departamento é obrigatório")
    String department,

    @NotNull(message = "O cargo é obrigatório")
    String role
) {}