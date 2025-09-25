package com.xworkz.loksabhaapp.exception;

public class PoliticianAgeNotGetByNameException extends RuntimeException{

    public PoliticianAgeNotGetByNameException(String errorMessage){
        super(errorMessage);
    }
}
