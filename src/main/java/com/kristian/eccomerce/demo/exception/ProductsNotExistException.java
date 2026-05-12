package com.kristian.eccomerce.demo.exception;

import java.util.Set;

public class ProductsNotExistException extends RuntimeException {
    public ProductsNotExistException(Set<Long> idsMissing){
        super("Error hay productos que no existe en la tienda sus ids: " + idsMissing
         );
    }
}
