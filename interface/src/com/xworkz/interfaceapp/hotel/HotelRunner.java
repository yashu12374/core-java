package com.xworkz.interfaceapp.hotel;

import com.xworkz.interfaceapp.hotel.impl.KanChanaHotelImpl;

public class HotelRunner {

    public static void main(String[] args) {

        Hotel hotel = new KanChanaHotelImpl();
        hotel.bookRoom();
        hotel.serveFood();
        hotel.checkout();
    }
}
