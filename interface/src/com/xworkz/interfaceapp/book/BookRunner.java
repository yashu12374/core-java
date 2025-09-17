package com.xworkz.interfaceapp.book;

import com.xworkz.interfaceapp.book.impl.NovelBookImpl;

public class BookRunner {

    public static void main(String[] args) {

        Book book = new NovelBookImpl();
        book.read();
        book.bookmark();
        book.open();
    }
}
