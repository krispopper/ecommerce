package com.kristian.eccomerce.demo.dtos;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record OrderDto(
    @NotNull(message="El id no puede ser nulo")
    @Min(value=1, message="El id debe ser un número positivo")
    Long id,
    @NotEmpty(message="La lista de productos en el pedido no puede estar vacía")
    List<@Valid OrderItemDto> items
) {

}
