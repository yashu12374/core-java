package com.xworkz.interfaceapp.pencil.impl;

import com.xworkz.interfaceapp.pencil.Pencil;

public class ColorPencilImpl implements Pencil {
    @Override
    public void write() {
        System.out.println("ColorPencil is writing on paper");
    }

    @Override
    public void erase() {
        System.out.println("ColorPencil erases the drawing");
    }

    @Override
    public void sharpen() {
        System.out.println("ColorPencil is sharpened");
    }
}
