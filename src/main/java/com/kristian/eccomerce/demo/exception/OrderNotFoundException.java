package com.kristian.eccomerce.demo.exception;

public class OrderNotFoundException extends RuntimeException{
    public OrderNotFoundException(){
        super("La orden buscada no existe");
    }
}
