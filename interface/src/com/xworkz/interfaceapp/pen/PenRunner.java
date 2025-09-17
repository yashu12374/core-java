package com.xworkz.interfaceapp.pen;

import com.xworkz.interfaceapp.pen.impl.BallPenImpl;
import com.xworkz.interfaceapp.pen.impl.GelPenImpl;

public class PenRunner {
    public static void main(String[] args) {

        Pen pen = new BallPenImpl();
        pen.write();
        pen.refill();
        pen.color();

        Pen pen1 = new GelPenImpl();
        pen1.write();
        pen1.refill();
        pen1.color();
    }
}
