package com.xworkz.instituteapp.exception;

public class TraineeAgeNotGetByTraineeNameException extends RuntimeException{

    public TraineeAgeNotGetByTraineeNameException(String errorMessage){
        super(errorMessage);
    }
}
