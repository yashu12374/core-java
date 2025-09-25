package com.xworkz.loksabhaapp.exception;

public class PoliticianStateNotGetByPoliticianNameException extends RuntimeException{

    public PoliticianStateNotGetByPoliticianNameException(String errorMessage){
        super(errorMessage);
    }
}
