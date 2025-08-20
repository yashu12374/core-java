package com.xworkz.network.net;

public class Network {

    private int networkId;
    public int getNetworkId(){
        return networkId;
    }
    public void setNetworkId(int networkId){
        this.networkId = networkId;
    }
    private String networkType;
    public String getNetworkType(){
        return networkType;
    }
    public void setNetworkType(String networkType){
        this.networkType = networkType;
    }
    private String providerName;
    public  String getProviderName(){
        return providerName;
    }
    public void setProviderName(String providerName){
        this.providerName = providerName;
    }
    private String speed;
    public String getSpeed(){
        return speed;
    }
    public void setSpeed(String speed){
        this.speed = speed;
    }
}
