package com.xworkz.temple;

import com.xworkz.temple.tem.Temple;

public class TempleRunner {
    public static void main(String[] args) {
        System.out.println("main started");
        Temple temple = new Temple();
        temple.setTempleId(102);
        temple.setTempleName("Basveshvara temple");
        temple.setTempleLocation("Bhadravathi");
        temple.setPinCode(577302l);
        temple.setEstablishedYear(1992);

        int templeId = temple.getTempleId();
        String templeName = temple.getTempleName();
        String templeLocation = temple.getTempleLocation();
        long pinCode = temple.getPinCode();
        int establishedYear = temple.getEstablishedYear();

        System.out.println("Temple Id: "+templeId);
        System.out.println("Temple name: "+templeName);
        System.out.println("Temple location: "+templeLocation);
        System.out.println("Temple pinCode: "+pinCode);
        System.out.println("Temple established year: "+establishedYear);
        System.out.println("main ended");
    }
}
