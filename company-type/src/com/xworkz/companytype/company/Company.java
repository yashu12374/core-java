package com.xworkz.companytype.company;

public class Company {

   private String companyName;

   public String getCompanyName(){
       return companyName;
   }
   public void setCompanyName(String companyName){
       this.companyName = companyName;
   }
   private String industryType;

   public String getIndustryType(){
       return industryType;
   }
   public void setIndustryType(String industryType) {
       this.industryType = industryType;
   }
   private String ceoName;

   public String getCeoName(){
       return ceoName;
   }
   public void setCeoName(String ceoName){
       this.ceoName = ceoName;
   }
   private int employeeCount;

   public int getEmployeeCount(){
       return employeeCount;
   }
   public void setEmployeeCount(int employeeCount){
       this.employeeCount = employeeCount;
   }
}
