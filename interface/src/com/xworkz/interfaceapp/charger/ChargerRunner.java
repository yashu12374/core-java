package com.xworkz.interfaceapp.charger;

import com.xworkz.interfaceapp.charger.impl.MobileChargerImpl;

public class ChargerRunner {
    public static void main(String[] args) {

        Charger charger = new MobileChargerImpl();
        charger.plugIn();
        charger.charge();
        charger.plugOut();
    }
}
