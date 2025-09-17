package com.xworkz.interfaceapp.doll.impl;

import com.xworkz.interfaceapp.doll.Doll;

public class BarbieImpl implements Doll {
    @Override
    public void dressUp() {
        System.out.println("Barbie is dressed up in a beautiful outfit");
    }

    @Override
    public void talk() {
        System.out.println("Barbie is talking");
    }

    @Override
    public void play() {
        System.out.println("Playing with Barbie");
    }
}
