package com.xworkz.libraryapp.exception;

public class BookPriceNotGetByBookIdException extends RuntimeException{

    public BookPriceNotGetByBookIdException(String errorMessage){
        super(errorMessage);
    }
}
