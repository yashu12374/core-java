package com.xworkz.googleapp;

import com.xworkz.googleapp.createaccount.GoogleUser;
import com.xworkz.googleapp.googleregister.GoogleAccount;

public class GoogleRunner {
    public static void main(String[] args) {
        System.out.println("main started");

        GoogleUser googleUser = new GoogleUser();

        googleUser.setFirstName("Yashaswini");
        googleUser.setLastName("K");
        googleUser.setUserName("yashukallesh46@gmail.com");
        googleUser.setDob("16-02-2004");
        googleUser.setGender("F");
        googleUser.setPhNum(7022887988l);
        googleUser.setPwd("Yashu@2004");
        googleUser.setConfirmPwd("Yashu@2004");

        GoogleAccount googleAccount = new GoogleAccount();
        googleAccount.createGoogleUser(googleUser);
        googleAccount.getGoogleAccount();
       /* System.out.println("First name: "+googleUser.getFirstName());
        System.out.println("Last name: "+googleUser.getLastName());
        System.out.println("User name: "+googleUser.getUserName());
        System.out.println("Date of birth: "+googleUser.getUserName());
        System.out.println("Gender: "+googleUser.getGender());
        System.out.println("Ph number: "+googleUser.getPhNum());
        System.out.println("Password: "+googleUser.getPwd());
        System.out.println("Confirm password: "+googleUser.getConfirmPwd());*/

        System.out.println("main ended");
    }
}
