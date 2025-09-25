package com.xworkz.amazonapp.exception;

public class ProductPriceNotGetByProductNameException extends RuntimeException{

    public ProductPriceNotGetByProductNameException(String errorMessage){
        super(errorMessage);
    }
}
