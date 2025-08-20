package com.xworkz.wireapp;

import com.xworkz.wireapp.wire.Wire;

public class WireRunner{

        public static void main(String[] args) {

            System.out.println("main started");

            Wire wire = new Wire();
            wire.setWireId(1);
            wire.setWireName("SignalLine");
            wire.setColor("Black");
            wire.setLengthMts(15);
            wire.setPrice(90.0);

            int wireId = wire.getWireId();
            String wireName = wire.getWireName();
            String color = wire.getColor();
            int lengthMts = wire.getLengthMts();
            double price = wire.getPrice();

            System.out.println("Wire id: "+wireId);
            System.out.println("Wire name: "+wireName);
            System.out.println("Wire color: "+color);
            System.out.println("Wire lengthMts: "+lengthMts);
            System.out.println("Wire price: "+price);
            System.out.println("main ended");
        }
    }


