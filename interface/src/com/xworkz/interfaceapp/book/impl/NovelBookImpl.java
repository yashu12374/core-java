package com.xworkz.interfaceapp.book.impl;

import com.xworkz.interfaceapp.book.Book;

public class NovelBookImpl implements Book {
    @Override
    public void read() {
        System.out.println("Reading the novel");
    }

    @Override
    public void bookmark() {
        System.out.println("Bookmarking the page in the novel");
    }

    @Override
    public void open() {
        System.out.println("Opening the novel to start reading");
    }
}
