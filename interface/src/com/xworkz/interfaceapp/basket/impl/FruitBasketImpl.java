package com.xworkz.interfaceapp.basket.impl;

import com.xworkz.interfaceapp.basket.Basket;

public class FruitBasketImpl implements Basket {
    @Override
    public void addItem() {
        System.out.println("Adding fruits into the FruitBasket");
    }

    @Override
    public void removeItem() {
        System.out.println("Removing fruits from the FruitBasket");
    }

    @Override
    public void carry() {
        System.out.println("Carrying the FruitBasket to the kitchen");
    }
}
