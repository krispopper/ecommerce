package com.kristian.eccomerce.demo.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kristian.eccomerce.demo.domain.services.ProductService;
import com.kristian.eccomerce.demo.dtos.CreateProductDto;
import com.kristian.eccomerce.demo.dtos.ProductDto;
import com.kristian.eccomerce.demo.dtos.UpdateStock;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;
    @PostMapping
    public ResponseEntity<ProductDto> createProduct(@RequestBody @Valid CreateProductDto productDto) {
        ProductDto product = productService.saveProduct(productDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(product);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> findProductById(@PathVariable @NotNull(message="El id es obligatorio") @Positive(message = "El id tiene que ser un número positivo") Long id) {
        ProductDto productDto = productService.findProductById(id);
        return ResponseEntity.ok().body(productDto);
    }

    @PatchMapping("/{id}/stock")
    public ResponseEntity<ProductDto> updateStock(@PathVariable @NotNull(message="El id es obligatorio")
        @Min(value = 1, message = "El id debe ser un número positivo") Long id, @RequestBody @Valid UpdateStock updateStock){
            ProductDto productDto = productService.updateStock(id, updateStock);
            return ResponseEntity.ok().body(productDto);
        }


    
    

}
