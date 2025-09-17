package com.xworkz.interfaceapp.bank;

import com.xworkz.interfaceapp.bank.impl.StateBankImpl;

public class BankRunner {

    public static void main(String[] args) {

        Bank bank = new StateBankImpl();
        bank.deposit();
        bank.withdraw();
        bank.checkBalance();

    }
}
