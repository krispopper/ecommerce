package com.kristian.eccomerce.demo.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kristian.eccomerce.demo.domain.services.OrderService;
import com.kristian.eccomerce.demo.dtos.OrderDto;
import com.kristian.eccomerce.demo.dtos.OrderResponseDto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;



@RestController
@RequestMapping("api/v1/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderResponseDto> createOrder(@Valid @RequestBody OrderDto orderDto) {
        return ResponseEntity.ok().body(orderService.createOrder(orderDto));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<OrderResponseDto> findOrderById(@PathVariable @NotNull(message="El id es obligatorio") @Positive(message="El id debe ser positivo") Long id) {
        return ResponseEntity.ok().body(orderService.findOrderById(id));
    }

    @GetMapping("/api/test")
    public String test() {
    return "Responde backend: " + System.getenv("INSTANCE");}
    


}
