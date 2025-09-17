package com.xworkz.interfaceapp.company.impl;

import com.xworkz.interfaceapp.company.Company;

public class TechCompanyImpl implements Company {
    @Override
    public void employee() {
        System.out.println("TechCompany is hiring new employees");
    }

    @Override
    public void launchingProduct() {
        System.out.println("TechCompany is launching a new product");
    }

    @Override
    public void paySalary() {
        System.out.println("TechCompany is paying salaries to employees");
    }
}
