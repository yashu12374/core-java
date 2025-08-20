package com.xworkz.amazonapp;

import com.xworkz.amazonapp.account.AmazonAccount;
import com.xworkz.amazonapp.user.AmazonUser;

public class AmazonRunner {
    public static void main(String[] args) {
        System.out.println("main started");

        AmazonUser amazonUser = new AmazonUser();
        amazonUser.setFirstName("Yashaswini");
        amazonUser.setLastName("K");
        amazonUser.setDob("16-02-2004");
        amazonUser.setGender("F");
        amazonUser.setPhNum(7022887988l);
        amazonUser.setEmail("yashukallesh46@gmail.com");
        amazonUser.setPwd("Yashu@2004");
        amazonUser.setConfirmPwd("Yashu@2004");

        AmazonAccount amazonAccount = new AmazonAccount();
        amazonAccount.createAmazonUser(amazonUser);
        amazonAccount.getAmazonAccount();
    }
}
