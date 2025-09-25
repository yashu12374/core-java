package com.xworkz.libraryapp.exception;

public class BookPagesNotGetByBookTitleException extends RuntimeException{

    public BookPagesNotGetByBookTitleException(String errorMessage){
        super(errorMessage);
    }
}
