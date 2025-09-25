package com.xworkz.loksabhaapp.exception;

public class ContactNumberNotGetByIdException extends RuntimeException{

    public ContactNumberNotGetByIdException(String errorMessage){
        super(errorMessage);
    }
}
