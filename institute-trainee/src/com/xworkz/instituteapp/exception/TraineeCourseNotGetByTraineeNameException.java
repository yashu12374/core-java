package com.xworkz.instituteapp.exception;

public class TraineeCourseNotGetByTraineeNameException extends RuntimeException{

    public TraineeCourseNotGetByTraineeNameException(String errorMessage){
        super(errorMessage);
    }
}
