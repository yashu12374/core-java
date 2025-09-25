package com.xworkz.libraryapp.exception;

public class BookAuthorNotGetByBookIdException extends RuntimeException{

    public BookAuthorNotGetByBookIdException(String errorMessage){
        super(errorMessage);
    }
}
