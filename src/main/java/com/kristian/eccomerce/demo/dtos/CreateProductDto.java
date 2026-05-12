package com.kristian.eccomerce.demo.dtos;

import java.math.BigDecimal;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateProductDto(
    @NotBlank(message="El nombre del producto es obligatorio")
    String name,
    @NotNull(message="El precio no puede ser nulo")
    @Positive(message="El precio no puede ser negativo")
    BigDecimal price,
    @Min(value=1, message="El stock del producto no puede ser menor a 1")
    @NotNull(message="El stock es obligatorio")
    Integer stock,
    @NotBlank(message="La descripción del producto es obligatoria")
    String description
) {

}
