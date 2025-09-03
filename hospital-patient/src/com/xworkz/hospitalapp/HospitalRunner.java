package com.xworkz.hospitalapp;

import com.xworkz.hospitalapp.hospital.Hospital;
import com.xworkz.hospitalapp.patient.Patient;


public class HospitalRunner {

    public static void main(String[] args) {

        System.out.println("main started");

        /*Patient patient = new Patient();
        patient.setPatientId(14);
        patient.setPatientName("Vinutha");
        patient.setAge(25);
        patient.setGender("Female");
        patient.setDisease("Malaria");
        patient.setAdmissionDate("12-07-2025");
        patient.setDoctorAssigned("Dr.Sandya");

        Hospital hospital = new Hospital();
        boolean patientAdded = hospital.addPatient(patient);

        if (patientAdded){
        hospital.getPatientInfo();
        }else {
            System.out.println("Application is not added");
        }*/

        Patient patient = new Patient();
        patient.setPatientId(1);
        patient.setPatientName("Vinutha");
        patient.setAge(25);
        patient.setGender("Female");
        patient.setDisease("Malaria");
        patient.setAdmissionDate("12-07-2025");
        patient.setDoctorAssigned("Dr.Sandya");
        System.out.println();

        Patient patient1 = new Patient();
        patient1.setPatientId(2);
        patient1.setPatientName("Vidya");
        patient1.setAge(22);
        patient1.setGender("Female");
        patient1.setDisease("Dengue Fever");
        patient1.setAdmissionDate("22-08-2025");
        patient1.setDoctorAssigned("Dr.Nagajar");

        Patient patient2 = new Patient();
        patient2.setPatientId(3);
        patient2.setPatientName("Dhanu");
        patient2.setAge(25);
        patient2.setGender("Male");
        patient2.setDisease("Chickenpox");
        patient2.setAdmissionDate("25-08-2025");
        patient2.setDoctorAssigned("Dr.Gagan");

        Hospital hospital = new Hospital();
        hospital.addPatient(patient);
        hospital.addPatient(patient1);
        hospital.addPatient(patient2);
        hospital.getAllPatients();

    }
}
