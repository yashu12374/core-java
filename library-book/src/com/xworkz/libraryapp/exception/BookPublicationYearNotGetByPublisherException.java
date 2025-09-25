package com.xworkz.libraryapp.exception;

public class BookPublicationYearNotGetByPublisherException extends RuntimeException{

    public BookPublicationYearNotGetByPublisherException(String errorMessage){
        super(errorMessage);
    }
}
