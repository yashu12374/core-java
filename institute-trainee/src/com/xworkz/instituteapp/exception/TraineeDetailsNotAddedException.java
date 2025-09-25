package com.xworkz.instituteapp.exception;

public class TraineeDetailsNotAddedException extends RuntimeException{

    public TraineeDetailsNotAddedException(String errorMessage){
        super(errorMessage);
    }
}
