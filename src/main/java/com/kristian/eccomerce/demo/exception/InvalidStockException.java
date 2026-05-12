package com.kristian.eccomerce.demo.exception;

public class InvalidStockException extends RuntimeException{
    public InvalidStockException(){
        super("El stock ingresado es invalido");
    }

}
