package com.xworkz.goldtype;

import com.xworkz.goldtype.gold.Gold;

public class GoldRunner {
    public static void main(String[] args) {
        System.out.println("main started");

        Gold gold = new Gold();
        gold.setGoldShopName("Kalyan jewellers");
        gold.setShopLocation("Shivmoga");
        gold.setGoldType("Necklace");
        gold.setPrice(28.640);

        String goldShopName = gold.getGoldShopName();
        String shopLocation = gold.getShopLocation();
        String goldType = gold.getGoldType();
        double price = gold.getPrice();

        System.out.println("Gold shop name: "+goldShopName);
        System.out.println("Gold shop location: "+shopLocation);
        System.out.println("Gold type: "+goldType);
        System.out.println("Gold price: "+price);

        System.out.println("main ended");
    }
}
