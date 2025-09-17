package com.xworkz.interfaceapp.lipstick;

import com.xworkz.interfaceapp.lipstick.impl.MatteLipstickImpl;

public class LipstickRunner {

    public static void main(String[] args) {

        Lipstick lipstick = new MatteLipstickImpl();
        lipstick.apply();
        lipstick.remove();
        lipstick.chooseShade();
    }
}
