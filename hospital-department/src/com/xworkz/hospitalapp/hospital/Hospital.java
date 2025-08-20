package com.xworkz.hospitalapp.hospital;

public class Hospital {

    private int hospitalId;

    public int getHospitalId(){
        return hospitalId;
    }
    public void setHospitalId(int hospitalId){
        this.hospitalId = hospitalId;
    }
    private String hospitalName;

    public String getHospitalName(){
        return hospitalName;
    }
    public void setHospitalName(String hospitalName){
        this.hospitalName = hospitalName;
    }
    private String hospitalLocation;

    public String getHospitalLocation(){
        return hospitalLocation;
    }
    public void setHospitalLocation(String hospitalLocation){
        this.hospitalLocation = hospitalLocation;
    }
    private int noOfDepartment;

    public int getNoOfDepartment(){
        return noOfDepartment;
    }
    public void setNoOfDepartment(int noOfDepartment){
        this.noOfDepartment = noOfDepartment;
    }
    private int noOfDoctors;

    public int getNoOfDoctors(){
        return noOfDoctors;
    }
    public void setNoOfDoctors(int noOfDoctors){
        this.noOfDoctors = noOfDoctors;
    }
}
