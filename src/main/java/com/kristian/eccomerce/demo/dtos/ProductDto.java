package com.kristian.eccomerce.demo.dtos;

import java.time.LocalDateTime;

public record ProductDto(
    Long id,
    String name,
    String description,
    Integer stock,
    LocalDateTime createdAt,
    LocalDateTime lastUpdate
) {

}
