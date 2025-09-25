package com.xworkz.companyapp.exception;

public class ProjectBudgetNotUpdateByProjectNameException extends RuntimeException{

    public ProjectBudgetNotUpdateByProjectNameException(String errorMessage){
        super(errorMessage);
    }
}
