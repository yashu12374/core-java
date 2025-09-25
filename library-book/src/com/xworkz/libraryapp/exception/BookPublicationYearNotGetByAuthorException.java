package com.xworkz.libraryapp.exception;

public class BookPublicationYearNotGetByAuthorException  extends RuntimeException{

    public BookPublicationYearNotGetByAuthorException(String errorMessage){
        super(errorMessage);
    }
}
