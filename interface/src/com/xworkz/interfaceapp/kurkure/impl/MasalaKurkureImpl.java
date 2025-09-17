package com.xworkz.interfaceapp.kurkure.impl;

import com.xworkz.interfaceapp.kurkure.Kurkure;

public class MasalaKurkureImpl implements Kurkure {
    @Override
    public void openPacket() {
        System.out.println("Opening the MasalaKurkure packet");
    }

    @Override
    public void eat() {
        System.out.println("Eating spicy MasalaKurkure");
    }

    @Override
    public void share() {
        System.out.println("Sharing MasalaKurkure with friends");
    }
}
