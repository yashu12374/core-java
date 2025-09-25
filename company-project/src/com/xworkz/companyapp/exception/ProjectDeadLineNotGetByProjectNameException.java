package com.xworkz.companyapp.exception;

public class ProjectDeadLineNotGetByProjectNameException extends RuntimeException{

    public ProjectDeadLineNotGetByProjectNameException(String errorMessage){
        super(errorMessage);
    }
}
