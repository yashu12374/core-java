package com.xworkz.interfaceapp.shampoo.impl;

import com.xworkz.interfaceapp.shampoo.Shampoo;

public class IndulekhaImpl implements Shampoo {
    @Override
    public void brand() {
        System.out.println("Shampoo brand Indulekha");
    }

    @Override
    public void weight() {
        System.out.println("Shampoo weight is 160ml");
    }

    @Override
    public void price() {
        System.out.println("Shampoo price 207.00");
    }
}
