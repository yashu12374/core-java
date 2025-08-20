package com.xworkz.storeapp.validator;

import com.xworkz.storeapp.app.Application;

public class AppValidator {

    Application application ;
    public boolean validateApplicationInfo(Application application){
        boolean appValidator = false;
        boolean isValid = false;
        boolean appNameValid = false;
        boolean appVersionValid = false;
        boolean updatedOnValid = false;
        boolean downloadsValid = false;
        boolean requiredOSValid = false;
        boolean inAppPurchasesValid = false;
        boolean offeredByValid = false;
        boolean releasedOnValid = false;

        if(application.getAppId() > 0){
            isValid = true;
        }
        else{
            System.out.println("Id is not valid");
        }
        if (application.getAppName() != null && !application.getAppName().isEmpty()){
            appNameValid = true;
        }
         else {
            System.out.println("App name is empty/null");
        }
         if (application.getAppVersion() != null && !application.getAppVersion().isEmpty()){
             appVersionValid = true;
         }
         else {
             System.out.println("App version is empty/null");
         }
         if(application.getUpdatedOn() != null && !application.getUpdatedOn().isEmpty()){
             updatedOnValid = true;
        }
         else {
             System.out.println("App updated on empty/null");
         }
         if(application.getDownloads() != null && !application.getDownloads().isEmpty()){
             downloadsValid = true;
         }
         else {
             System.out.println("App downloads is empty/null");
         }
         if (application.getRequiredOS() != null && !application.getRequiredOS().isEmpty()){
             requiredOSValid = true;
        }
         else {
             System.out.println("App required os is empty/null");
         }
         if (application.getInAppPurchases() != null && !application.getInAppPurchases().isEmpty()){
             inAppPurchasesValid = true;
         }
         else {
             System.out.println("App is app purchases is empty/null");
         }
         if (application.getOfferedBy() != null && !application.getOfferedBy().isEmpty()){
             offeredByValid = true;
         }
         else {
             System.out.println("App is offered by is empty/null");
         }
         if (application.getReleasedOn() != null && !application.getReleasedOn().isEmpty()){
             releasedOnValid = true;
         }
         else {
             System.out.println("App released on is empty/null");
         }
         if ( isValid && appNameValid && appVersionValid && updatedOnValid && downloadsValid && requiredOSValid && inAppPurchasesValid && offeredByValid && releasedOnValid ){
             appValidator = true;
         }
        return appValidator;
    }
}
