package com.xworkz.interfaceapp.hotel.impl;

import com.xworkz.interfaceapp.hotel.Hotel;

public class KanChanaHotelImpl implements Hotel {
    @Override
    public void bookRoom() {
        System.out.println("Room booked in Kanchana Hotel");
    }

    @Override
    public void serveFood() {
        System.out.println("Kanchana hotel is serving food in rooms");
    }

    @Override
    public void checkout() {
        System.out.println("Checked out from Kanchana hotel");
    }
}
