package com.xworkz.interfaceapp.basket;

import com.xworkz.interfaceapp.basket.impl.FruitBasketImpl;

public class BasketRunner {
    public static void main(String[] args) {
        Basket basket = new FruitBasketImpl();
        basket.addItem();
        basket.removeItem();
        basket.carry();
    }
}
