package com.xworkz.interfaceapp.printer.impl;

import com.xworkz.interfaceapp.printer.Printer;



public class InkjetPrinterImpl implements Printer {
    @Override
    public void print() {
        System.out.println("Inkjet printer prints high quality color documents");
    }

    @Override
    public void scan() {
        System.out.println("Inkjet printer scans photos and documents");
    }

    @Override
    public void copy() {
        System.out.println("Inkjet printer makes copies of documents");
    }
}
