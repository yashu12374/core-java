package com.xworkz.storeapp.app;

public class Application {

    public Application(){

    }
    public Application(int appId,String appName,String appVersion,String updatedOn,String downloads,String requiredOS,String inAppPurchases,String offeredBy,String releasedOn){
        this.appId = appId;
        this.appName = appName;
        this.appVersion = appVersion;
        this.updatedOn = updatedOn;
        this.downloads = downloads;
        this.requiredOS = requiredOS;
        this.inAppPurchases = inAppPurchases;
        this.offeredBy = offeredBy;
        this.releasedOn = releasedOn;
    }
    private int appId;
    private String appName;
    private String appVersion;
    private String updatedOn;
    private String downloads;
    private String requiredOS;
    private String inAppPurchases;
    private String offeredBy;
    private String releasedOn;

    public int getAppId(){
        return appId;
    }

    public void setAppId(int appId) {
        this.appId = appId;
    }
    public String getAppName(){
        return appName;
    }

    public void setAppName(String appName) {
        this.appName = appName;
    }
    public String getAppVersion(){
        return appVersion;
    }
    public void setAppVersion(String appVersion){
        this.appVersion = appVersion;
    }
    public String getUpdatedOn(){
        return updatedOn;
    }

    public void setUpdatedOn(String updatedOn) {
        this.updatedOn = updatedOn;
    }
    public String getDownloads(){
        return downloads;
    }

    public void setDownloads(String downloads) {
        this.downloads = downloads;
    }
    public String getRequiredOS() {
        return requiredOS;
    }

    public void setRequiredOS(String requiredOS) {
        this.requiredOS = requiredOS;
    }
    public String getInAppPurchases() {
        return inAppPurchases;
    }

    public void setInAppPurchases(String inAppPurchases) {
        this.inAppPurchases = inAppPurchases;
    }
    public String getOfferedBy(){
        return offeredBy;
    }
    public void setOfferedBy(String offeredBy){
        this.offeredBy = offeredBy;
    }
    public String getReleasedOn(){
        return releasedOn;
    }

    public void setReleasedOn(String releasedOn) {
        this.releasedOn = releasedOn;
    }
}
