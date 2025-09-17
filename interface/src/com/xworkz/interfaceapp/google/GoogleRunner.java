package com.xworkz.interfaceapp.google;

import com.xworkz.interfaceapp.google.impl.GoogleAppImpl;

public class GoogleRunner {

    public static void main(String[] args) {

        Google google = new GoogleAppImpl();
        google.openMap();
        google.openMap();
        google.sendEmail();
    }
}
