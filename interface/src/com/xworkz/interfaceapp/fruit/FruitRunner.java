package com.xworkz.interfaceapp.fruit;

import com.xworkz.interfaceapp.fruit.impl.AppleImpl;

public class FruitRunner {

    public static void main(String[] args) {

        Fruit fruit = new AppleImpl();
        fruit.fruitName();
        fruit.weight();
        fruit.price();
    }
}
