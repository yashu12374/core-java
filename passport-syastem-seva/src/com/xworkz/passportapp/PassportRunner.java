package com.xworkz.passportapp;

import com.xworkz.passportapp.passportseva.PassportSeva;
import com.xworkz.passportapp.user.PassportUser;

public class PassportRunner {
    public static void main(String[] args) {

        System.out.println("main started");

        PassportUser passportUser = new PassportUser();
        passportUser.setCpvLocation("PO");
        passportUser.setDcdrLocation("Bengalure");
        passportUser.setGivenName("Yashaswini");
        passportUser.setSurName("K");
        passportUser.setDob("16-02-2004");
        passportUser.setEmail("yashukallesh46@gmail.com");
        passportUser.setIsEmailLoginSame(true);
        passportUser.setLoginId("yashukallesh46@gmail.com");
        passportUser.setPwd("Yashu@2004");
        passportUser.setConformPwd("Yashu@2004");
        passportUser.setHintQuestion("Birth place");
        passportUser.setHintAnswer("Bhadravathi");
        passportUser.setCaptcha("KR34GD");

        PassportSeva passportSeva = new PassportSeva();
        passportSeva.createPassportUser(passportUser);

        String cpvLocation = passportUser.getCpvLocation();
        String dcdrLocation = passportUser.getDcdrLocation();
        String givenName = passportUser.getGivenName();
        String surName = passportUser.getSurName();
        String dob = passportUser.getDob();
        String email = passportUser.getEmail();
        boolean isEmailLoginSame = passportUser.getIsEmailLoginSame();
        String loginId = passportUser.getLoginId();
        String pwd = passportUser.getPwd();
        String conformPwd = passportUser.getConformPwd();
        String hintQuestion = passportUser.getHintQuestion();
        String hintAnswer = passportUser.getHintAnswer();
        String captcha = passportUser.getCaptcha();

        System.out.println("CpvLocation: "+cpvLocation);
        System.out.println("DcdrLocation: "+dcdrLocation);
        System.out.println("GivenName: "+givenName);
        System.out.println("SurName: "+surName);
        System.out.println("DOB: "+dob);
        System.out.println("Email: "+email);
        System.out.println("IsEmailloginSame: "+isEmailLoginSame);
        System.out.println("LoginId : "+loginId);
        System.out.println("Password: "+pwd);
        System.out.println("Conform password: "+conformPwd);
        System.out.println("HintQuestion: "+hintQuestion);
        System.out.println("HintAnswer: "+hintAnswer);
        System.out.println("Captcha: "+captcha);

        System.out.println("main ended");
    }
}
