package com.xworkz.interfaceapp.food;

import com.xworkz.interfaceapp.food.impl.RestaurantImpl;

public class FoodRunner {
    public static void main(String[] args) {

        Food food = new RestaurantImpl();
        food.prepare();
        food.serve();
        food.order();
    }
}
