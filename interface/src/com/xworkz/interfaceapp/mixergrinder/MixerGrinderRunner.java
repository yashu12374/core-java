package com.xworkz.interfaceapp.mixergrinder;

import com.xworkz.interfaceapp.mixergrinder.impl.PreethiImpl;

public class MixerGrinderRunner {

    public static void main(String[] args) {

        MixerGrinder mixerGrinder = new PreethiImpl();
        mixerGrinder.color();
        mixerGrinder.price();
        mixerGrinder.brand();
    }
}
