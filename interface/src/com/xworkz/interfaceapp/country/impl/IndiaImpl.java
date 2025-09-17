package com.xworkz.interfaceapp.country.impl;

import com.xworkz.interfaceapp.country.Country;

public class IndiaImpl implements Country {
    @Override
    public void countryName() {
        System.out.println("Country name India");
    }

    @Override
    public void numberState() {
        System.out.println("State in India 28");
    }

    @Override
    public void primeMinisterName() {
        System.out.println("India prime minister Narendra Modi");
    }
}
