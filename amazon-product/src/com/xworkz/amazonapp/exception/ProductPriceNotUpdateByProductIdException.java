package com.xworkz.amazonapp.exception;

public class ProductPriceNotUpdateByProductIdException extends RuntimeException{

    public ProductPriceNotUpdateByProductIdException(String errorMessage){
        super(errorMessage);
    }
}
