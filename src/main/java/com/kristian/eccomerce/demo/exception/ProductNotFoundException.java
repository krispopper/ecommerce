package com.kristian.eccomerce.demo.exception;

public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException(){
        super("El producto buscado no fue encontrado");
    }

}
