package com.xworkz.interfaceapp.chair;

import com.xworkz.interfaceapp.chair.impl.OfficeChairImpl;
import com.xworkz.interfaceapp.chair.impl.PlasticChairImpl;

public class ChairRunner {
    public static void main(String[] args) {

        Chair chair = new PlasticChairImpl();
        chair.sit();
        chair.fold();
        chair.move();

        Chair chair1 = new OfficeChairImpl();
        chair1.sit();
        chair1.fold();
        chair1.move();
    }
}
