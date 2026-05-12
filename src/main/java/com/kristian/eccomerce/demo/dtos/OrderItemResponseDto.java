package com.kristian.eccomerce.demo.dtos;

import java.math.BigDecimal;

public record OrderItemResponseDto(
    Long id,
    Integer quantity,
    BigDecimal price,
    BigDecimal total
) {

}
