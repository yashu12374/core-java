package com.xworkz.companyapp.exception;

public class ProjectManagerNotGetByDomainException extends RuntimeException{

    public ProjectManagerNotGetByDomainException(String errorMessage){
        super(errorMessage);
    }
}
