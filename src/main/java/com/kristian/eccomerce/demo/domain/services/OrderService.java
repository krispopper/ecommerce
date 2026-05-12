package com.kristian.eccomerce.demo.domain.services;

import com.kristian.eccomerce.demo.dtos.OrderDto;
import com.kristian.eccomerce.demo.dtos.OrderResponseDto;

public interface OrderService {
    OrderResponseDto createOrder(OrderDto orderDto);
    OrderResponseDto findOrderById(Long id);

}
