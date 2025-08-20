package com.xworkz.statetype;

import com.xworkz.statetype.state.State;

public class StateRunner {
    public static void main(String[] args) {
        System.out.println("main started");

        State state = new State();
        state.setStateName("Karnataka");
        state.setChiefMinister("Siddaramaiah");
        state.setNumberOfDistricts(31);
        state.setOfficialLanguage("Kannada");
        state.setPopulation(68679000l);

        String stateName = state.getStateName();
        String chiefMinister = state.getChiefMinister();
        int numberOfDistricts = state.getNumberOfDistricts();
        String officialLanguage = state.getOfficialLanguage();
        long population = state.getPopulation();

        System.out.println("State name: "+stateName);
        System.out.println("State chiefMinister: "+chiefMinister);
        System.out.println("State number of districts: "+numberOfDistricts);
        System.out.println("State official language: "+officialLanguage);
        System.out.println("State population: "+population);
        System.out.println("main ended");
   }
}
