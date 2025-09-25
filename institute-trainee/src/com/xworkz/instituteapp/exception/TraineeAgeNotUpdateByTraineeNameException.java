package com.xworkz.instituteapp.exception;

public class TraineeAgeNotUpdateByTraineeNameException extends RuntimeException{

    public TraineeAgeNotUpdateByTraineeNameException(String errorMessage){
        super(errorMessage);
    }
}
