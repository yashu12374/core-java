package com.xworkz.interfaceapp.google.impl;

import com.xworkz.interfaceapp.google.Google;

public class GoogleAppImpl implements Google {
    @Override
    public void search() {
        System.out.println("Searching on Google");
    }

    @Override
    public void openMap() {
        System.out.println("Opening Google Maps");
    }

    @Override
    public void sendEmail() {
        System.out.println("Sending an email via Gmail");
    }
}
