package com.xworkz.amazonapp.user;

public class AmazonUser {

    private String firstName;
    private String lastName;
    private String dob;
    private String gender;
    private long phNum;
    private String email;
    private String pwd;
    private String confirmPwd;

    public String getFirstName(){
        return firstName;
    }
    public void setFirstName(String firstName){
        this.firstName = firstName;
    }
    public String getLastName(){
        return lastName;
    }
    public void setLastName(String lastName){
        this.lastName = lastName;
    }
    public String getDob(){
        return dob;
    }
    public void setDob(String dob){
        this.dob = dob;
    }
    public String getGender(){
        return gender;
    }
    public void setGender(String gender){
        this.gender = gender;
    }

    public long getPhNum() {
        return phNum;
    }
    public void setPhNum(long phNum){
        this.phNum = phNum;
    }
    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public String getPwd(){
        return pwd;
    }
    public void setPwd(String pwd){
        this.pwd = pwd;
    }
    public String getConfirmPwd(){
        return confirmPwd;
    }
    public void setConfirmPwd(String confirmPwd){
        this.confirmPwd = confirmPwd;
    }
}
