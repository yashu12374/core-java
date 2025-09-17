package com.xworkz.interfaceapp.gold;

import com.xworkz.interfaceapp.gold.impl.GoldRingImpl;

public class GoldRunner {

    public static void main(String[] args) {
        Gold gold = new GoldRingImpl();
        gold.shine();
        gold.melt();
        gold.wear();

    }
}
