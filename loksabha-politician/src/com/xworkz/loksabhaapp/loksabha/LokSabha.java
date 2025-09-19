package com.xworkz.loksabhaapp.loksabha;

import com.xworkz.loksabhaapp.politician.Politician;
import com.xworkz.loksabhaapp.validator.PoliticianValidator;

public class LokSabha {

    public LokSabha(int size){
        politicians = new Politician[size];
    }

    Politician[] politicians ;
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

    public boolean updatePartyNameByPoliticianName(String politicianName,String updatePartyName){
        boolean partyNameUpdate = false;

        for (Politician politician:this.politicians){
            if (politician.getName().equals(politicianName)){
                politician.setPartyName(updatePartyName);
                System.out.println("Update Party name");
                partyNameUpdate = true;
            }
        }
        if (partyNameUpdate == false) System.out.println("Politician name"+politicianName+"does not exist");
        return partyNameUpdate;
    }

    public boolean updateConstituencyByPoliticianId(int politicianId,String updateConstituency){
        boolean constituencyUpdate = false;

        for (Politician politician:this.politicians){
            if (politician.getPoliticianId()==politicianId){
                politician.setConstituency(updateConstituency);
                System.out.println("Update Constituency");
                constituencyUpdate = true;
            }
        }
        if (constituencyUpdate == false) System.out.println("Politician Id" +politicianId+ "does not exist");
        return constituencyUpdate;
    }

    public boolean updateAgeByPoliticianId(int politicianId1, int updateAge){
        boolean ageUpdate = false;

        for (Politician politician:this.politicians){
            if (politician.getPoliticianId()==politicianId1){
                politician.setAge(updateAge);
                System.out.println("Update Age");
                ageUpdate=true;
            }
        }
        if (ageUpdate == false) System.out.println("Politician id"+politicianId1+"does not exits");
        return ageUpdate;
    }

    public boolean updateContactNumberByPoliticianName(String name, String updateContactNumber){
        boolean contactNumberUpdate = false;

        for (Politician politician : this.politicians){
            if (politician.getName().equals(name)){
                politician.setContactNumber(updateContactNumber);
                System.out.println("Update contact number");
                contactNumberUpdate=true;
            }
        }
        if (contactNumberUpdate == false) System.out.println("Politician name"+name+"does not exit");
        return contactNumberUpdate;
    }

    public String getPoliticianNameByPoliticianId(int politicianId){
        String name = null;

        for (Politician politician : this.politicians){
            if (politician.getPoliticianId()==politicianId){
                return politician.getName();
            }
        }
        if (name != null) System.out.println("Politician name is not found with politician id"+politicianId);
        return name;
    }

    public int getAgeByPoliticianName(String politicianName3){
    int age = 0;

        for (Politician politician : this.politicians){
            if (politician.getName().equals(politicianName3)){
                return politician.getAge();
            }
        }
        if (age != 0) System.out.println("Politician age is not found with politician name"+politicianName3);
        return age;
    }

    public String getContactNumberByPoliticianId(int politicianId2){
        String contactNumber = null;

        for (Politician politician:this.politicians){
            if (politician.getPoliticianId()==politicianId2){
                return politician.getContactNumber();
            }
        }
        if (contactNumber == null) System.out.println("Politician contact number is not found with politician id"+politicianId2);
        return contactNumber;
    }

    public String getStateByPoliticianName(String name1){
        String state = null;

        for (Politician politician:this.politicians){
            if (politician.getName().equals(name1)){
                return politician.getState();
            }
        }
        if (state != null) System.out.println("Politician state is not found with politician name"+name1);
        return state;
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


