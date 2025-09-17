package com.xworkz.interfaceapp.mobile;

import com.xworkz.interfaceapp.mobile.impl.NokiaImpl;
import com.xworkz.interfaceapp.mobile.impl.OnePlusImpl;

public class MobileRunner {
    public static void main(String[] args) {

        Mobile mobile = new NokiaImpl();
        mobile.brand();
        mobile.network();
        mobile.price();

        Mobile mobile1 = new OnePlusImpl();
        mobile1.brand();
        mobile1.network();
        mobile1.price();
    }
}
