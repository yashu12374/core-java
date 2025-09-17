package com.xworkz.interfaceapp.laptop;

import com.xworkz.interfaceapp.laptop.impl.DellLaptopImpl;
import com.xworkz.interfaceapp.laptop.impl.HPLaptopImpl;

public class LaptopRunner {

    public static void main(String[] args) {

        Laptop laptop = new HPLaptopImpl();
        laptop.brand();
        laptop.modelName();
        laptop.price();

        Laptop laptop1 = new DellLaptopImpl();
        laptop1.brand();
        laptop1.modelName();
        laptop1.price();
    }
}
