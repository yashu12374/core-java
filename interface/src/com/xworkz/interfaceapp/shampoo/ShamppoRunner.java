package com.xworkz.interfaceapp.shampoo;

import com.xworkz.interfaceapp.shampoo.impl.IndulekhaImpl;

public class ShamppoRunner {

    public static void main(String[] args) {

        Shampoo shampoo = new IndulekhaImpl();
        shampoo.brand();
        shampoo.weight();
        shampoo.price();
    }
}
