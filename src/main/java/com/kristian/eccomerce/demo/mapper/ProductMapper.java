package com.kristian.eccomerce.demo.mapper;


import com.kristian.eccomerce.demo.domain.entities.Product;
import com.kristian.eccomerce.demo.dtos.CreateProductDto;
import com.kristian.eccomerce.demo.dtos.ProductDto;

public class ProductMapper {

    public static Product toProduct(CreateProductDto dto){
        Product product = new Product();
        product.setName(dto.name());
        product.setPrice(dto.price());
        product.setDescription(dto.description());
        product.setStock(dto.stock());
        return product;
    }

    public static ProductDto toDto(Product product){
        return new ProductDto(product.getId(),product.getName(), product.getDescription(), product.getStock(), product.getCreatedAt(), product.getUpdatedAt());
    }

}
