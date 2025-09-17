package com.xworkz.interfaceapp.biscuit;

import com.xworkz.interfaceapp.biscuit.impl.BourBorImpl;

public class BiscuitRunner {
    public static void main(String[] args) {
        Biscuit biscuit = new BourBorImpl();
        biscuit.biscuitName();
        biscuit.weight();
        biscuit.price();
    }
}
