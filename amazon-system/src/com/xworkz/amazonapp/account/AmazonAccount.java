package com.xworkz.amazonapp.account;

import com.xworkz.amazonapp.user.AmazonUser;

public class AmazonAccount {

    AmazonUser amazonUser;

    public boolean createAmazonUser(AmazonUser amazonUser) {
        boolean createAmazonUserValid = false;
        boolean firstNameValid = false;
        boolean lastNameValid = false;
        boolean dobValid = false;
        boolean genderValid = false;
        boolean phNumValid = false;
        boolean emailValid = false;
        boolean pwdValid = false;
        boolean confirmPwdValid = false;

        if (amazonUser.getFirstName() != null) {
            firstNameValid = true;
        } else {
            System.out.println("First name is not valid");
        }
        if (amazonUser.getLastName() != null) {
            lastNameValid = true;
        } else {
            System.out.println("Last name is not valid");
        }
        if (amazonUser.getDob() != null) {
            dobValid = true;
        } else {
            System.out.println("Date of birth iss not valid");
        }
        if (amazonUser.getGender() != null) {
            genderValid = true;
        } else {
            System.out.println("Gender is not valid");
        }
        if (amazonUser.getPhNum() != 0) {
            phNumValid = true;
        } else {
            System.out.println("Ph number is not valid");
        }
        if(amazonUser.getEmail() != null){
            emailValid = true;
        }
        else {
            System.out.println("Email is not valid");
        }
        if (amazonUser.getPwd() != null) {
            pwdValid = true;
        } else {
            System.out.println("Password is not valid");
        }
        if (amazonUser.getConfirmPwd() != null) {
            confirmPwdValid = true;
        } else {
            System.out.println("Confirm password is not valid");
        }
        if (firstNameValid && lastNameValid && dobValid && genderValid && phNumValid && pwdValid && confirmPwdValid) {
            this.amazonUser = amazonUser;
            createAmazonUserValid = true;
        }
        return createAmazonUserValid;
    }
    public void getAmazonAccount(){
        System.out.println("First name: "+amazonUser.getFirstName());
        System.out.println("Last name: "+amazonUser.getLastName());
        System.out.println("Date of birth: "+amazonUser.getDob());
        System.out.println("Gender: "+amazonUser.getGender());
        System.out.println("Phone number: "+amazonUser.getPhNum());
        System.out.println("Email: "+amazonUser.getEmail());
        System.out.println("Password: "+amazonUser.getPwd());
        System.out.println("Confirm password: "+amazonUser.getConfirmPwd());
    }
}
