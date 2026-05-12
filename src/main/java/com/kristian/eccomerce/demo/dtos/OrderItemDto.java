package com.kristian.eccomerce.demo.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record OrderItemDto(
    @NotNull(message="El id no puede ser nulo")
    @Positive(message="El id tiene que ser un número positivo")
    Long id,
    @NotNull(message="La cantidad no puede ser nula")
    @Min(value = 1, message="La cantidad debe ser al menos 1")
    Integer quantity
) {

}
