package com.kristian.eccomerce.demo.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record UpdateStock(
    @NotNull(message="la cantidad no puede ser nula")
    @Min(value=1, message="la cantidad debe ser positiva")
    Integer quantity
) {

}
