package com.xworkz.hotelapp;

import com.xworkz.hotelapp.hotel.Hotel;

public class HotelRunner {

    public static void main(String[] args) {

        System.out.println("main started");

        Hotel hotel = new Hotel();
        hotel.setHotelId(14);
        hotel.setHotelName("Matura");
        hotel.setHotelLocation("Bhadravathi");
        hotel.setNoOfWorkers(25);

        int hotelId = hotel.getHotelId();
        String hotelName = hotel.getHotelName();
        String hotelLocation = hotel.getHotelLocation();
        int noOfWorkers = hotel.getNoOfWorkers();

        System.out.println("Hotel Id: "+hotelId);
        System.out.println("Hotel name: "+hotelName);
        System.out.println("Hotel location: "+hotelLocation);
        System.out.println("Hotel number of workers: "+noOfWorkers);
        System.out.println("main ended");
    }
}
