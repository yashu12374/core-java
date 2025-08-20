package com.xworkz.juiceapp;

import com.xworkz.juiceapp.juice.JuiceShop;

public class JuiceShopRunner {

    public static void main(String[] args) {
        System.out.println("main started");

        JuiceShop juiceShop = new JuiceShop();
        juiceShop.setShopName("Kanchana Juiceshop");
        juiceShop.setNoOfJuice(15);
        juiceShop.setShopLocation("Manjunath nagar");
        juiceShop.setJuiceNames("Orange juice");
        juiceShop.setJuicePrice(60.00);

        String shopName = juiceShop.getShopName();
        int noOfJuice = juiceShop.getNoOfJuice();
        String shopLocation = juiceShop.getShopLocation();
        String juiceNames = juiceShop.getJuiceNames();
        double juicePrice = juiceShop.getJuicePrice();

        System.out.println("JuiceShop name: "+shopName);
        System.out.println("Number of juices: "+noOfJuice);
        System.out.println("Shop location: "+shopLocation);
        System.out.println("Juice name is: "+juiceNames);
        System.out.println("Juice price: "+juicePrice);
        System.out.println("main ended");

    }
}
