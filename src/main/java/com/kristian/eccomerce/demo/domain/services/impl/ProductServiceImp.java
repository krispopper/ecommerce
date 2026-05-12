package com.kristian.eccomerce.demo.domain.services.impl;

import org.springframework.stereotype.Service;

import com.kristian.eccomerce.demo.domain.entities.Product;
import com.kristian.eccomerce.demo.domain.services.ProductService;
import com.kristian.eccomerce.demo.dtos.CreateProductDto;
import com.kristian.eccomerce.demo.dtos.ProductDto;
import com.kristian.eccomerce.demo.dtos.UpdateStock;
import com.kristian.eccomerce.demo.exception.InvalidStockException;
import com.kristian.eccomerce.demo.exception.ProductNotFoundException;
import com.kristian.eccomerce.demo.mapper.ProductMapper;
import com.kristian.eccomerce.demo.repository.ProductRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImp implements ProductService {
    private final ProductRepository productRepository;

    @Override
    @Transactional
    public ProductDto saveProduct(CreateProductDto createProductDto){
        Product product = productRepository.save(ProductMapper.toProduct(createProductDto));
        return ProductMapper.toDto(product);
    }

    @Override
    @Transactional
    public ProductDto findProductById(Long id){
        Product product = productRepository.findById(id).orElseThrow(ProductNotFoundException::new);
        return ProductMapper.toDto(product);
    }

    @Override
    @Transactional
    public ProductDto updateStock(Long id, UpdateStock stock){
        if(stock.quantity() <= 0){throw new InvalidStockException();}
        Product product = productRepository.findById(id).orElseThrow(ProductNotFoundException::new);
        product.updateStock(stock.quantity());
        return ProductMapper.toDto(product);
    }

}
