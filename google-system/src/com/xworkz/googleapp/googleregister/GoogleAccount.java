package com.xworkz.googleapp.googleregister;

import com.xworkz.googleapp.createaccount.GoogleUser;

public class GoogleAccount {

    GoogleUser googleUser ;
    public boolean createGoogleUser(GoogleUser googleUser){
        boolean createGoogleUserValid = false;
        boolean firstNameValid = false;
        boolean lastNameValid = false;
        boolean userNameValid = false;
        boolean dobValid = false;
        boolean genderValid = false;
        boolean phNumValid = false;
        boolean pwdValid = false;
        boolean confirmPwdValid = false;

    if(googleUser.getFirstName() != null){
        firstNameValid = true;
    }
    else {
        System.out.println("First name is not valid");
    }
    if(googleUser.getLastName() != null){
        lastNameValid = true;
    }
    else {
        System.out.println("Last name is not valid");
    }
    if(googleUser.getUserName() != null){
        userNameValid = true;
    }
    else {
        System.out.println("User name is not valid");
    }
    if(googleUser.getDob() != null){
        dobValid = true;
    }
    else{
        System.out.println("Date of birth is not valid");
    }
    if(googleUser.getGender() != null){
        genderValid = true;
    }
    else {
        System.out.println("Gender is not valid");
    }
    if(googleUser.getPhNum() != 0){
        phNumValid = true;
    }
    else{
        System.out.println("Phone number is not valid");
    }
    if(googleUser.getPwd() != null){
        pwdValid = true;
    }
    else {
        System.out.println("Password is not valid");
    }
    if(googleUser.getConfirmPwd() != null && googleUser.getPwd() == googleUser.getConfirmPwd()){
        confirmPwdValid = true;
    }
    else{
        System.out.println("Confirm password is not valid");
    }
    if(firstNameValid && lastNameValid && userNameValid && dobValid &&  genderValid && phNumValid && pwdValid && confirmPwdValid){
        this.googleUser = googleUser;
        createGoogleUserValid = true;
    }
    return createGoogleUserValid;
    }
    public void getGoogleAccount(){
        System.out.println("First name: "+googleUser.getFirstName());
        System.out.println("Last name: "+googleUser.getLastName());
        System.out.println("User name: "+googleUser.getUserName());
        System.out.println("Date of birth: "+googleUser.getUserName());
        System.out.println("Gender: "+googleUser.getGender());
        System.out.println("Ph number: "+googleUser.getPhNum());
        System.out.println("Password: "+googleUser.getPwd());
        System.out.println("Confirm password: "+googleUser.getConfirmPwd());
    }

}
