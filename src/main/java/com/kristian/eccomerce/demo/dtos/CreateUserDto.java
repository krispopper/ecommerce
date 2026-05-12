package com.kristian.eccomerce.demo.dtos;


import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;

public record CreateUserDto(
    @NotBlank(message="El nombre es obligatorio")
    String name,
    @NotBlank(message="El apellido es obligatorio")
    String lastName,
    @Past(message="La fecha debe ser anterior a hoy")
    @NotNull(message="La fecha es obligatoria")
    LocalDate birthDate
) {

}
