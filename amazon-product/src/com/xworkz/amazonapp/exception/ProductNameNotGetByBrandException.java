package com.xworkz.amazonapp.exception;

public class ProductNameNotGetByBrandException extends RuntimeException{

    public ProductNameNotGetByBrandException(String errorMessage){
        super(errorMessage);
    }
}
