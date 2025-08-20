package com.xworkz.companytype;

import com.xworkz.companytype.company.Company;

public class CompanyRunner {
    public static void main(String[] args) {

        System.out.println("main started");

        Company company = new Company();
        company.setCompanyName("IBM");
        company.setIndustryType("Software");
        company.setCeoName("Arvind Krishna");
        company.setEmployeeCount(150);

        String companyName = company.getCompanyName();
        String industryType = company.getIndustryType();
        String ceoName = company.getCeoName();
        int employeeCount = company.getEmployeeCount();

        System.out.println("Company name: "+companyName);
        System.out.println("Industry type: "+industryType);
        System.out.println("Company CEO name: "+ceoName);
        System.out.println("Company employee count: "+employeeCount);
        System.out.println("main ended");
    }
}
