package com.xworkz.interfaceapp.jewellery;

import com.xworkz.interfaceapp.jewellery.impl.NosePinImpl;

public class JewelleryRunner {

    public static void main(String[] args) {

        Jewellery jewellery = new NosePinImpl();
        jewellery.type();
        jewellery.weight();
        jewellery.price();
    }
}
