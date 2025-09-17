package com.xworkz.interfaceapp.car;

import com.xworkz.interfaceapp.car.impl.MahindraCarImpl;
import com.xworkz.interfaceapp.car.impl.SuzukiCarImpl;

public class CarRunner {
    public static void main(String[] args) {

        Car car = new MahindraCarImpl();
        car.start();
        car.stop();
        car.brake();

        Car car1 = new SuzukiCarImpl();
        car1.start();
        car1.stop();
        car1.brake();
    }
}
