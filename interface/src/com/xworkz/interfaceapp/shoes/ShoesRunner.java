package com.xworkz.interfaceapp.shoes;

import com.xworkz.interfaceapp.shoes.impl.SportsShoesImpl;

public class ShoesRunner {
    public static void main(String[] args) {

        Shoes shoes = new SportsShoesImpl();
        shoes.wear();
        shoes.walk();
        shoes.clean();
    }
}
