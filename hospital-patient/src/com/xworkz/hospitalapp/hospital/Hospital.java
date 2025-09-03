package com.xworkz.hospitalapp.hospital;

import com.xworkz.hospitalapp.patient.Patient;
import com.xworkz.hospitalapp.validator.PatientValidator;
import sun.text.normalizer.UCharacter;

public class Hospital {
    Patient[] patients = new Patient[3];
    int index;

    public boolean addPatient(Patient patient){
        boolean isPatientAdded = false;
        if (patient != null){
            patients[index++]=patient;
            isPatientAdded=true;
        }
        else {
            System.out.println("Invalid patient");
        }
        return isPatientAdded;
    }
    public void getAllPatients() {
        System.out.println("List of Patient are : "+patients.length);
        for (Patient patient : patients) {
            System.out.println("The patientId is: " + patient.getPatientId());
            System.out.println("The patientName : " + patient.getPatientName());
            System.out.println("The patient age : " + patient.getAge());
            System.out.println("The patient gender : " + patient.getGender());
            System.out.println("The patient disease: " + patient.getDisease());
            System.out.println("The patient admission date: " + patient.getAdmissionDate());
            System.out.println("The patient doctor assigned: " + patient.getDoctorAssigned());
            System.out.println("");
        }
    }
}
/*Patient patient;
    public boolean addPatient(Patient patient){
        boolean isPatinetAdded = false;

        boolean isPatientInfoValid = false;

        PatientValidator patientValidator = new PatientValidator();

        isPatientInfoValid = patientValidator.validatePatientInfo(patient);

        if (isPatientInfoValid) {
            this.patient = patient;
            isPatinetAdded = true;
        }
        return isPatinetAdded;
    }
public void getPatientInfo(){
    System.out.println("Patient id: "+patient.getPatientId());
    System.out.println("Patient name: "+patient.getPatientName());
    System.out.println("Patient age: "+patient.getAge());
    System.out.println("Patient gender: "+patient.getGender());
    System.out.println("Patient disease: "+patient.getDisease());
    System.out.println("Patient admission date: "+patient.getAdmissionDate());
    System.out.println("Patient doctor assigned: "+patient.getDoctorAssigned());
}*/

