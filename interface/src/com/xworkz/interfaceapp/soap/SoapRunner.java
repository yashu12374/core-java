package com.xworkz.interfaceapp.soap;

import com.xworkz.interfaceapp.soap.impl.MedimixImpl;

public class SoapRunner {

    public static void main(String[] args) {

        Soap soap = new MedimixImpl();
        soap.brand();
        soap.weight();
        soap.price();
    }
}
