package com.kristian.eccomerce.demo.exception;

public class InsufficientStockException extends RuntimeException{
    public InsufficientStockException(Long id){
        super("El producto con id: " + id + " no tiene el stock suficiente del pedido" 
        );
    }

}
