package com.xworkz.statetype.state;

public class State {

   private String stateName;

   public String getStateName(){
       return stateName;
   }
   public void setStateName(String stateName){
       this.stateName = stateName;
   }
   private String chiefMinister;

   public String getChiefMinister(){
       return chiefMinister;
   }
   public void setChiefMinister(String chiefMinister){
       this.chiefMinister = chiefMinister;
   }
   private int numberOfDistricts;

    public int getNumberOfDistricts() {
        return numberOfDistricts;
    }
    public void setNumberOfDistricts(int numberOfDistricts){
        this.numberOfDistricts = numberOfDistricts;
    }
    private String officialLanguage;

    public String getOfficialLanguage(){
        return officialLanguage;
    }
    public void setOfficialLanguage(String officialLanguage){
        this.officialLanguage = officialLanguage;
    }
    private long population;

    public long getPopulation(){
        return population;
    }
    public void setPopulation(long population){
        this.population = population;
    }

}
