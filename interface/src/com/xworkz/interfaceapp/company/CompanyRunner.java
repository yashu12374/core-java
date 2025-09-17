package com.xworkz.interfaceapp.company;

import com.xworkz.interfaceapp.company.impl.TechCompanyImpl;

public class CompanyRunner {

    public static void main(String[] args) {

        Company company = new TechCompanyImpl();
        company.employee();
        company.launchingProduct();
        company.paySalary();
    }
}
