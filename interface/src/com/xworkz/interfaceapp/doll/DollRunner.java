package com.xworkz.interfaceapp.doll;

import com.xworkz.interfaceapp.doll.impl.BarbieImpl;

public class DollRunner {
    public static void main(String[] args) {

        Doll doll = new BarbieImpl();
        doll.dressUp();
        doll.play();
        doll.talk();
    }
}
