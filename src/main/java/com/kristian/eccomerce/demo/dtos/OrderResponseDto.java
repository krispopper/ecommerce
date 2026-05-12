package com.kristian.eccomerce.demo.dtos;

import java.math.BigDecimal;
import java.util.List;

public record OrderResponseDto(
    Long id,
    Long idUSer,
    List<OrderItemResponseDto> items,
    BigDecimal total
) {

}
