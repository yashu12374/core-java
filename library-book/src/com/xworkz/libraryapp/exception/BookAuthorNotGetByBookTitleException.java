package com.xworkz.libraryapp.exception;

public class BookAuthorNotGetByBookTitleException extends RuntimeException{

    public BookAuthorNotGetByBookTitleException(String errorMessage){
        super(errorMessage);
    }


}
