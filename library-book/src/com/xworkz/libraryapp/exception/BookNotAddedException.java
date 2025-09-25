package com.xworkz.libraryapp.exception;

//custom unchecked Exception

public class BookNotAddedException extends RuntimeException{

    public BookNotAddedException(String errorMessage){
super(errorMessage);
    }
}
