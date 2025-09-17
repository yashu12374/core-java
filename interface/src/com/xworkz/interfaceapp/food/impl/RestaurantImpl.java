package com.xworkz.interfaceapp.food.impl;

import com.xworkz.interfaceapp.food.Food;

public class RestaurantImpl implements Food {
    @Override
    public void prepare() {
        System.out.println("Restaurant is preparing food");
    }

    @Override
    public void serve() {
        System.out.println("Restaurant is serving the food");
    }

    @Override
    public void order() {
        System.out.println("Customer has placed a food order");
    }
}
