package com.xworkz.interfaceapp.tv;

import com.xworkz.interfaceapp.tv.impl.LEDTvImpl;
import com.xworkz.interfaceapp.tv.impl.SmartTvImpl;

public class TvRunner {
    public static void main(String[] args) {

        Tv tv = new SmartTvImpl();
        tv.powerOn();
        tv.changeChannel();
        tv.powerOff();

        Tv tv1 = new LEDTvImpl();
        tv1.powerOn();
        tv1.changeChannel();
        tv1.powerOff();
    }
}
