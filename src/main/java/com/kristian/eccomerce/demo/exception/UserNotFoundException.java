package com.kristian.eccomerce.demo.exception;

public class UserNotFoundException extends RuntimeException{
    public UserNotFoundException(){
        super("El usuario buscado no fue encontrado");
    }
}
