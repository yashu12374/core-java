package com.xworkz.interfaceapp.printer;

import com.xworkz.interfaceapp.printer.impl.InkjetPrinterImpl;

public class PrinterRunner {
    public static void main(String[] args) {

        Printer printer = new InkjetPrinterImpl();
        printer.print();
        printer.scan();
        printer.copy();

    }
}
