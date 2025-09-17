package com.xworkz.interfaceapp.door.impl;

import com.xworkz.interfaceapp.door.Door;

public class MainDoorImpl implements Door {
    @Override
    public void open() {
        System.out.println("MainDoor is opened");
    }

    @Override
    public void close() {
        System.out.println("MainDoor is closed");
    }

    @Override
    public void lock() {
        System.out.println("MainDoor is locked");
    }
}
