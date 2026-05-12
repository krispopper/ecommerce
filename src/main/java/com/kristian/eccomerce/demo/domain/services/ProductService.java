package com.kristian.eccomerce.demo.domain.services;

import com.kristian.eccomerce.demo.dtos.CreateProductDto;
import com.kristian.eccomerce.demo.dtos.ProductDto;
import com.kristian.eccomerce.demo.dtos.UpdateStock;

public interface ProductService {
    ProductDto saveProduct(CreateProductDto createProductDto);
    ProductDto findProductById(Long id);
    ProductDto updateStock(Long id, UpdateStock stock);
}
