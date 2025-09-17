package com.xworkz.interfaceapp.door;

import com.xworkz.interfaceapp.door.impl.MainDoorImpl;

public class DoorRunner {
    public static void main(String[] args) {

        Door door = new MainDoorImpl();
        door.open();
        door.close();
        door.lock();
    }
}
