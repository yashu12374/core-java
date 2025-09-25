package com.xworkz.companyapp.exception;

public class ProjectBudgetNotGetByProjectIdException extends RuntimeException{

    public ProjectBudgetNotGetByProjectIdException(String errorMessage){
        super(errorMessage);
    }
}
