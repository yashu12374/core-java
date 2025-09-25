package com.xworkz.amazonapp.exception;

public class ProductBrandNotGetByProductNameException extends RuntimeException{

    public ProductBrandNotGetByProductNameException(String errorMessage){
        super(errorMessage);
    }
}
