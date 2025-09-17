package com.xworkz.interfaceapp.pencil;

import com.xworkz.interfaceapp.pencil.impl.ColorPencilImpl;

public class PencilRunner {
    public static void main(String[] args) {

        Pencil pencil = new ColorPencilImpl();
        pencil.write();
        pencil.erase();
        pencil.sharpen();
    }
}
