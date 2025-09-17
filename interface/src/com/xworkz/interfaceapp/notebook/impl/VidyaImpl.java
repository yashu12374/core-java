package com.xworkz.interfaceapp.notebook.impl;

import com.xworkz.interfaceapp.notebook.NoteBook;

public class VidyaImpl implements NoteBook {
    @Override
    public void brand() {
        System.out.println("NoteBook brand is Vidya");
    }

    @Override
    public void color() {
        System.out.println("NoteBook color is orange");
    }

    @Override
    public void price() {
        System.out.println("NoteBook price 25.00");
    }
}
