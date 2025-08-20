package com.xworkz.hospitalapp;

import com.xworkz.hospitalapp.hospital.Hospital;

public class HospitalRunner {
    public static void main(String[] args) {
        System.out.println("main started");

        Hospital hospital = new Hospital();
        hospital.setHospitalId(123);
        hospital.setHospitalName("Max hospital");
        hospital.setHospitalLocation("Shivmoga");
        hospital.setNoOfDepartment(10);
        hospital.setNoOfDoctors(20);

        int hospitalId = hospital.getHospitalId();
        String hospitalName = hospital.getHospitalName();
        String hospitalLocation = hospital.getHospitalLocation();
        int noOfDepartment = hospital.getNoOfDepartment();
        int noOfDoctors = hospital.getNoOfDoctors();

        System.out.println("Hospital Id: "+hospitalId);
        System.out.println("Hospital name: "+hospitalName);
        System.out.println("Hospital location: "+hospitalLocation);
        System.out.println("Number of department in hospital: "+noOfDepartment);
        System.out.println("Number of doctors in hospital: "+noOfDoctors);
        System.out.println("main ended");
    }
}
