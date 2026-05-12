package com.kristian.eccomerce.demo.dtos;

import java.time.LocalDateTime;

public record UserCreated(
    Long id,
    String name,
    String lastName,
    LocalDateTime createdAt
) {

}
