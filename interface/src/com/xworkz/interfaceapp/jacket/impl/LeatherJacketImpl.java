package com.xworkz.interfaceapp.jacket.impl;

import com.xworkz.interfaceapp.jacket.Jacket;

public class LeatherJacketImpl implements Jacket {
    @Override
    public void wear() {
        System.out.println("Wearing a stylish leather jacket1");
    }

    @Override
    public void zipUp() {
        System.out.println("Zipping up the leather jacket securely");
    }

    @Override
    public void wash() {
        System.out.println("Cleaning leather jacket carefully");
    }
}
