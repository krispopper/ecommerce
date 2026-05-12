package com.kristian.eccomerce.demo.mapper;

import java.math.BigDecimal;
import java.util.List;

import com.kristian.eccomerce.demo.domain.entities.Order;
import com.kristian.eccomerce.demo.dtos.OrderItemResponseDto;
import com.kristian.eccomerce.demo.dtos.OrderResponseDto;

public class OrderMapper {

    public static OrderResponseDto orderToDto(Order order){
        List<OrderItemResponseDto> itemsDto = order.getItems().stream()
                                                    .map(p -> new OrderItemResponseDto(p.getId(), p.getQuantity(),
                                                p.getPrice(), p.getPrice().multiply(BigDecimal.valueOf(p.getQuantity()))))
                                                .toList();
        OrderResponseDto orderDto = new OrderResponseDto(order.getId(), order.getUser().getId(), itemsDto, order.getTotal());
        return orderDto;
    }

    

}
