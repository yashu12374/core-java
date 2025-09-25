package com.xworkz.loksabhaapp.exception;

public class ContactNumberNotUpdateByNameException extends RuntimeException{

    public ContactNumberNotUpdateByNameException(String errorMessage){
        super(errorMessage);
    }
}
