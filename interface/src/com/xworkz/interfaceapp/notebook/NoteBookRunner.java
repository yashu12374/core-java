package com.xworkz.interfaceapp.notebook;

import com.xworkz.interfaceapp.notebook.impl.VidyaImpl;

public class NoteBookRunner {

    public static void main(String[] args) {

        NoteBook noteBook = new VidyaImpl();
        noteBook.brand();
        noteBook.color();
        noteBook.price();
    }
}
