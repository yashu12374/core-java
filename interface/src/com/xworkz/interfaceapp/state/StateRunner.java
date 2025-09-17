package com.xworkz.interfaceapp.state;

import com.xworkz.interfaceapp.state.impl.Karnataka;

public class StateRunner {

    public static void main(String[] args) {

        State state = new Karnataka();
        state.stateName();
        state.cmName();
        state.festival();
    }
}
