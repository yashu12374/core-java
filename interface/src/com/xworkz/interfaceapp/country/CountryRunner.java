package com.xworkz.interfaceapp.country;

import com.xworkz.interfaceapp.country.impl.IndiaImpl;

public class CountryRunner {

    public static void main(String[] args) {

        Country country = new IndiaImpl();
        country.countryName();
        country.numberState();
        country.primeMinisterName();
    }
}
