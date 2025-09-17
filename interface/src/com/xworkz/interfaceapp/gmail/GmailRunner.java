package com.xworkz.interfaceapp.gmail;

import com.xworkz.interfaceapp.gmail.impl.PersonalGmailImpl;

public class GmailRunner {

    public static void main(String[] args) {

        Gmail gmail = new PersonalGmailImpl();
        gmail.sendEmail();
        gmail.receiveEmail();
        gmail.deleteEmail();
    }
}
