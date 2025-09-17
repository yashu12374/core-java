package com.xworkz.interfaceapp.gmail.impl;

import com.xworkz.interfaceapp.gmail.Gmail;

public class PersonalGmailImpl implements Gmail {
    @Override
    public void sendEmail() {
        System.out.println("PersonalGmail Sending an email");
    }

    @Override
    public void receiveEmail() {
        System.out.println("PersonalGmail Receiving an email");
    }

    @Override
    public void deleteEmail() {
        System.out.println("PersonalGmail Deleting an email");
    }
}
