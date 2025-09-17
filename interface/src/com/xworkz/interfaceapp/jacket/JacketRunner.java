package com.xworkz.interfaceapp.jacket;

import com.xworkz.interfaceapp.jacket.impl.LeatherJacketImpl;

public class JacketRunner {

    public static void main(String[] args) {

        Jacket jacket = new LeatherJacketImpl();
        jacket.wear();
        jacket.zipUp();
        jacket.wash();
    }
}
