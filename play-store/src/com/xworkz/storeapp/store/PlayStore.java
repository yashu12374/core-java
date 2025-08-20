package com.xworkz.storeapp.store;


import com.xworkz.storeapp.app.Application;
import com.xworkz.storeapp.validator.AppValidator;

public class PlayStore {

   Application application;

   public boolean addApplication(Application application){
       boolean isApplicationAdded = false;
       boolean isApplicationInfoValid = false;

       AppValidator appValidator = new AppValidator();

       isApplicationInfoValid = appValidator.validateApplicationInfo(application);

       if(isApplicationInfoValid){
           this.application = application;
           isApplicationAdded = true;
       }
        return isApplicationAdded;
   }

    public void getAppInfo() {

        System.out.println("App Id: "+application.getAppId());
        System.out.println("App name: "+application.getAppName());
        System.out.println("App version: "+application.getAppVersion());
        System.out.println("App updated on: "+application.getUpdatedOn());
        System.out.println("App downloads: "+application.getDownloads());
        System.out.println("App required os: "+application.getRequiredOS());
        System.out.println("App inAppPurchases: "+application.getInAppPurchases());
        System.out.println("App offered by: "+application.getOfferedBy());
        System.out.println("App released on: "+application.getReleasedOn());
    }
}
