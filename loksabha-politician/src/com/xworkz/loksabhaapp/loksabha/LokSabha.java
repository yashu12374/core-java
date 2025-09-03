package com.xworkz.loksabhaapp.loksabha;

import com.xworkz.loksabhaapp.politician.Politician;
import com.xworkz.loksabhaapp.validator.PoliticianValidator;

public class LokSabha {

    Politician[] politicians = new Politician[12];
    int index;

    public boolean addPolitician(Politician politician){
        boolean isPoliticianAdded = false;
        if (politician != null){
            politicians[index++] = politician;
            isPoliticianAdded = true;
        }
        else {
            System.out.println("Invalid Politician");
        }
        return isPoliticianAdded;
    }
    public void getPolitician(){
        System.out.println("List of politicians: "+politicians.length);
        for (Politician politician:politicians){
            System.out.println("Politician ID: " + politician.getPoliticianId());
            System.out.println("Politician Name: " + politician.getName());
            System.out.println("Party Name: " + politician.getPartyName());
            System.out.println("Constituency: " + politician.getConstituency());
            System.out.println("Age: " + politician.getAge());
            System.out.println("State: " + politician.getState());
            System.out.println("Contact Number: " + politician.getContactNumber());
            System.out.println("");
        }
    }

    /*Politician politician;

    public boolean addPoliticianDetails(Politician politician) {
        boolean isAdded = false;
        boolean isInfoValid = false;

        PoliticianValidator validator = new PoliticianValidator();
        isInfoValid = validator.validatePoliticianInfo(politician);

        if (isInfoValid) {
            this.politician = politician;
            isAdded = true;
        }
        return isAdded;
    }

    public void getPoliticianInfo() {
        System.out.println("Politician ID: " + politician.getPoliticianId());
        System.out.println("Politician Name: " + politician.getName());
        System.out.println("Party Name: " + politician.getPartyName());
        System.out.println("Constituency: " + politician.getConstituency());
        System.out.println("Age: " + politician.getAge());
        System.out.println("State: " + politician.getState());
        System.out.println("Contact Number: " + politician.getContactNumber());
    }*/
}


