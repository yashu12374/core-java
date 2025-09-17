package com.xworkz.interfaceapp.bank.impl;

import com.xworkz.interfaceapp.bank.Bank;

public class StateBankImpl implements Bank {
    @Override
    public void deposit() {
        System.out.println("Depositing money in StateBank");
    }

    @Override
    public void withdraw() {
        System.out.println("Withdrawing money from StateBank");
    }

    @Override
    public void checkBalance() {
        System.out.println("Checking account balance in StateBank");
    }
}
