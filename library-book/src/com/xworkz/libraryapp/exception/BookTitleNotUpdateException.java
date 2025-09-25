package com.xworkz.libraryapp.exception;

public class BookTitleNotUpdateException extends RuntimeException{

    public BookTitleNotUpdateException(String errorMessage){
       super(errorMessage);
    }
}
