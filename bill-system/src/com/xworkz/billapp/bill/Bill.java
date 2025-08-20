package com.xworkz.billapp.bill;

public class Bill {

    private int billId;
    public int getBillId(){
        return billId;
    }
    public void setBillId(int billId){
        this.billId = billId;
    }
    private String billType;
    public String getBillType(){
        return billType;
    }
    public void setBillType(String billType){
        this.billType = billType;
    }
    private String planType ;
    public String getPlanType(){
        return planType;
    }
    public void setPlanType(String planType){
        this.planType = planType;
    }
    private double billAmountWithTax;
    public double getBillAmountWithTax(){
        return billAmountWithTax;
    }
    public void setBillAmountWithTax(double billAmountWithTax){
        this.billAmountWithTax = billAmountWithTax;
    }
    private String billIssueDate;
    public String getBillIssueDate(){
        return billIssueDate;
    }
    public void setBillIssueDate(String billIssueDate){
        this.billIssueDate = billIssueDate;
    }
    private String paymentMethod;
    public String getPaymentMethod(){
        return paymentMethod;
    }
    public void setPaymentMethod(String paymentMethod){
        this.paymentMethod = paymentMethod;
    }
    private String billDueDate;
    public String getBillDueDate(){
        return billDueDate;
    }
    public void setBillDueDate(String billDueDate){
        this.billDueDate = billDueDate;
    }
} 
