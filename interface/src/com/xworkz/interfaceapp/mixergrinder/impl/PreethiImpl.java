package com.xworkz.interfaceapp.mixergrinder.impl;

import com.xworkz.interfaceapp.mixergrinder.MixerGrinder;

public class PreethiImpl implements MixerGrinder {
    @Override
    public void brand() {
        System.out.println("Mixer grinder brand Preeti");
    }

    @Override
    public void price() {
        System.out.println("Mixer grinder price 5000.00");
    }

    @Override
    public void color() {
        System.out.println("Mixer grinder color Blue");
    }
}
