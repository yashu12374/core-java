package com.xworkz.interfaceapp.sweet.impl;

import com.xworkz.interfaceapp.sweet.Sweet;

public class MysurPackImpl implements Sweet {
    @Override
    public void bakeryName() {
        System.out.println("BakeryName Padma ");
    }

    @Override
    public void sweetName() {
        System.out.println("SweetName MysurPack ");
    }

    @Override
    public void price() {
        System.out.println("Mysur pack price 500.00");
    }
}
