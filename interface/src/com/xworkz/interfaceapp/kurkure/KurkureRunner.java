package com.xworkz.interfaceapp.kurkure;

import com.xworkz.interfaceapp.kurkure.impl.MasalaKurkureImpl;

public class KurkureRunner {

    public static void main(String[] args) {

        Kurkure kurkure = new MasalaKurkureImpl();
        kurkure.openPacket();
        kurkure.eat();
        kurkure.share();
    }
}
