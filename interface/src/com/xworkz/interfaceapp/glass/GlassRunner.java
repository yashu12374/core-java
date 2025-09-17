package com.xworkz.interfaceapp.glass;

import com.xworkz.interfaceapp.glass.impl.JuiceGlassImpl;

public class GlassRunner {

    public static void main(String[] args) {

        Glass glass = new JuiceGlassImpl();
        glass.type();
        glass.color();
        glass.price();
    }
}
