package com.xworkz.interfaceapp.shirt;

import com.xworkz.interfaceapp.shirt.impl.CasualShirtImpl;

public class ShirtRunner {
    public static void main(String[] args) {

        Shirt shirt = new CasualShirtImpl();
        shirt.wear();
        shirt.wash();
        shirt.iron();
    }
}
