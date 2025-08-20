package com.xworkz.network;

import com.xworkz.network.net.Network;

public class NetworkRunner {
    public static void main(String[] args) {

        System.out.println("main started");

        Network network = new Network();
        network.setNetworkId(125);
        network.setNetworkType("Internet");
        network.setProviderName("Jio");
        network.setSpeed("4G,5G");

        int networkId = network.getNetworkId();
        String networkType = network.getNetworkType();
        String providerName = network.getProviderName();
        String speed = network.getSpeed();

        System.out.println("Network ID: "+networkId);
        System.out.println("Network type: "+networkType);
        System.out.println("Network provider: "+providerName);
        System.out.println("Network speed: "+speed);
        System.out.println("main ended");
    }
}
