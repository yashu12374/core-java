package com.xworkz.amazonapp.exception;

public class ProductNameNotUpdateByProductIdException extends RuntimeException{

    public ProductNameNotUpdateByProductIdException(String errorMessage){
        super(errorMessage);
    }
}
