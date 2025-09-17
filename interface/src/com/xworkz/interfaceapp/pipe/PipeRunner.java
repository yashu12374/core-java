package com.xworkz.interfaceapp.pipe;

import com.xworkz.interfaceapp.pipe.impl.WaterPipeImpl;

public class PipeRunner {

    public static void main(String[] args) {

        Pipe pipe = new WaterPipeImpl();
        pipe.connect();
        pipe.carryWater();
        pipe.disconnect();

    }
}
