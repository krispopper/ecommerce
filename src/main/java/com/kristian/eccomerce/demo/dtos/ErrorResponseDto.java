package com.kristian.eccomerce.demo.dtos;

import java.time.LocalDateTime;

public record ErrorResponseDto(
    LocalDateTime timeStamp,
    String path,
    int status,
    String code,
    String message,
    Object details
) {


}
