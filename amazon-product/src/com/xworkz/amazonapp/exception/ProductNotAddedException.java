package com.xworkz.amazonapp.exception;

public class ProductNotAddedException extends RuntimeException{

    public ProductNotAddedException(String errorMessage){
        super(errorMessage);
    }
}
