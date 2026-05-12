package com.kristian.eccomerce.demo.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import com.kristian.eccomerce.demo.dtos.ErrorResponseDto;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private ResponseEntity<ErrorResponseDto> buildResponse(String message, 
        HttpStatus status, String code, 
        HttpServletRequest request,
        Object details){
            ErrorResponseDto error = new ErrorResponseDto(
                LocalDateTime.now(),
                request.getRequestURI(),
                status.value(),
                code,
                message,
                details
            );
        return ResponseEntity.status(status).body(error);    
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> UserNotFound(UserNotFoundException ex, HttpServletRequest request){
        return buildResponse(ex.getMessage(), HttpStatus.NOT_FOUND, "NOT_FOUND", request, null);
    }
    
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorResponseDto> invalidArguments(ConstraintViolationException ex, HttpServletRequest request){
        Map<String, String> details = new HashMap<>();
        ex.getConstraintViolations().forEach(violation -> {
            String field = violation.getPropertyPath().toString();
            String message = violation.getMessage();
            details.put(field, message);
        });
        return buildResponse("Error de validación", HttpStatus.BAD_REQUEST, "INVALID_ARGUMENTS", request, details);
    }


    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponseDto> typeErrorArgument(MethodArgumentTypeMismatchException ex, HttpServletRequest request){
        return buildResponse("Error en el tipo de dato", HttpStatus.BAD_REQUEST, "INVALID_ARGUMENT", request, null);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDto> argumentNotValid(MethodArgumentNotValidException ex, HttpServletRequest request){
        Map<String, String> details = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> {
            details.put(error.getField(), error.getDefaultMessage());
        });
        return buildResponse("Error de validación", HttpStatus.BAD_REQUEST, "INVALID_ARGUMENTS", request, details);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponseDto> handleJsonError(HttpMessageNotReadableException ex, HttpServletRequest request){
        return buildResponse("Error en el formato json enviado", HttpStatus.BAD_REQUEST, "INVALID_JSON", request, null);
    }

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> productNotFound(ProductNotFoundException ex, HttpServletRequest request){
        return buildResponse(ex.getMessage(), HttpStatus.NOT_FOUND , "PRODUCT_NOT_FOUND", request, null);
    }

    @ExceptionHandler(ProductsNotExistException.class)
    public ResponseEntity<ErrorResponseDto> productsNotExist(ProductsNotExistException ex, HttpServletRequest request){
        return buildResponse(ex.getMessage(), HttpStatus.NOT_FOUND, "PRODUCT_NOT_EXIST", request, null);
    }

    @ExceptionHandler(InsufficientStockException.class)
    public ResponseEntity<ErrorResponseDto> invalidStock(InsufficientStockException ex, HttpServletRequest request){
        return buildResponse(ex.getMessage(), HttpStatus.CONFLICT, "INVALID_STOCK", request, null);
    }

    @ExceptionHandler(OrderNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> orderNotFound(OrderNotFoundException ex, HttpServletRequest request){
        return buildResponse(ex.getMessage(), HttpStatus.NOT_FOUND, "ORDER_NOT_FOUND", request, null);
    }
    

}
