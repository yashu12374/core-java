package com.xworkz.companyapp.exception;

public class ProjectManagerNotUpdateByProjectNameException extends RuntimeException{

    public ProjectManagerNotUpdateByProjectNameException(String errorMessage){
        super(errorMessage);
    }
}
