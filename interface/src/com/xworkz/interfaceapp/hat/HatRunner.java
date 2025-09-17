package com.xworkz.interfaceapp.hat;

import com.xworkz.interfaceapp.hat.impl.BaseballCapImpl;

public class HatRunner {
    public static void main(String[] args) {

        Hat hat = new BaseballCapImpl();
        hat.wear();
        hat.remove();
        hat.clean();
    }
}
