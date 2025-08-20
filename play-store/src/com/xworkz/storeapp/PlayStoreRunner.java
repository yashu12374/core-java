package com.xworkz.storeapp;

import com.xworkz.storeapp.app.Application;
import com.xworkz.storeapp.store.PlayStore;

public class PlayStoreRunner {

    public static void main(String[] args) {

        Application application = new Application();
        application.setAppId(12);
        application.setAppName("WhatsApp Messenger");
        application.setAppVersion("2.25.21.82");
        application.setUpdatedOn("2-Apr-2010");
        application.setDownloads("10,000,000,000+downloads");
        application.setRequiredOS("Android 5.0 and up");
        application.setInAppPurchases("50.00- 2,000,00 per item");
        application.setOfferedBy("WhatsApp LLC");
        application.setReleasedOn("18-Oct-2010");


        PlayStore playStore = new PlayStore();
        boolean applicationAdded = playStore.addApplication(application);
        if(applicationAdded){
            playStore.getAppInfo();
        }else {
            System.out.println("Application is not added");
        }

        Application application1 = new Application(14,null,"393.1.0.50.76","11-Aug-2025","5,000,000,000+downloads","Android 9 and up","5.00-3,29,900.00","Instagram","3-Apr-2012");
        PlayStore playStore1 = new PlayStore();
        boolean applicationAdded1 = playStore1.addApplication(application1);

        if(applicationAdded1){
            playStore1.getAppInfo();
        }else{
            System.out.println("Application is not added");
        }
    }
}
