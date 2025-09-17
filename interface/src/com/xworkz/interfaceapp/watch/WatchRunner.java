package com.xworkz.interfaceapp.watch;

import com.xworkz.interfaceapp.watch.impl.TitanWatchImpl;

public class WatchRunner {

    public static void main(String[] args) {

        Watch watch = new TitanWatchImpl();
        watch.brand();
        watch.color();
        watch.price();
    }
}
