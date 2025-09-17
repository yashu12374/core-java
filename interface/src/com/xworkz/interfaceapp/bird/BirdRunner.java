package com.xworkz.interfaceapp.bird;

import com.xworkz.interfaceapp.bird.impl.ParrotImpl;

public class BirdRunner {
    public static void main(String[] args) {

        Bird bird = new ParrotImpl();
        bird.fly();
        bird.eat();
        bird.sing();
    }
}
