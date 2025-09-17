package com.xworkz.interfaceapp.charger.impl;

import com.xworkz.interfaceapp.charger.Charger;

public class MobileChargerImpl implements Charger {
    @Override
    public void plugIn() {
        System.out.println("MobileCharger is plugged into the socket");
    }

    @Override
    public void charge() {
        System.out.println("MobileCharger is charging the phone");
    }

    @Override
    public void plugOut() {
        System.out.println("MobileCharger is unplugged from the socket");
    }
}
