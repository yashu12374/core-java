package com.xworkz.interfaceapp.fan;

import com.xworkz.interfaceapp.fan.impl.CeilingFanImpl;
import com.xworkz.interfaceapp.fan.impl.TableFan;

public class FanRunner {
    public static void main(String[] args) {

        Fan fan = new CeilingFanImpl();
        fan.switchOn();
        fan.changeSpeed();
        fan.switchOff();

        Fan fan1 = new TableFan();
        fan1.switchOn();
        fan1.changeSpeed();
        fan1.switchOff();
    }
}
