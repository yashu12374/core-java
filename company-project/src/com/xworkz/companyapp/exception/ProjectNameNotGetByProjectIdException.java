package com.xworkz.companyapp.exception;

public class ProjectNameNotGetByProjectIdException extends RuntimeException{

    public ProjectNameNotGetByProjectIdException(String errorMessage){
        super(errorMessage);
    }
}
