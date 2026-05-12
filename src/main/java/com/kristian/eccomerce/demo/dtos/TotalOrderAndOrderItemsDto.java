package com.kristian.eccomerce.demo.dtos;

import java.math.BigDecimal;
import java.util.List;

import com.kristian.eccomerce.demo.domain.entities.OrderItem;

import jakarta.persistence.criteria.Order;

public record TotalOrderAndOrderItemsDto(
    BigDecimal total,
    List<OrderItem> orderItems,
    Order order
) {

}
