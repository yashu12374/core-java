package com.xworkz.interfaceapp.hat.impl;

import com.xworkz.interfaceapp.hat.Hat;

public class BaseballCapImpl implements Hat {
    @Override
    public void wear() {
        System.out.println("Wearing a baseball cap for casual outing");
    }

    @Override
    public void remove() {
        System.out.println("Removing the baseball cap when indoors");
    }

    @Override
    public void clean() {
        System.out.println("Cleaning baseball cap with mild detergent");
    }
}
