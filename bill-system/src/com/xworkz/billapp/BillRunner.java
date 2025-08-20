package com.xworkz.billapp;

import com.xworkz.billapp.bill.Bill;

public class BillRunner {
    public static void main(String[] args) {
        System.out.println("main started");

        Bill bill = new Bill();
        bill.setBillId(14);
        bill.setBillType("Water");
        bill.setBillAmountWithTax(120.00);
        bill.setBillIssueDate("06-08-2025");
        bill.setBillDueDate("20-08-2025");
        bill.setPaymentMethod("Online , Offline");

        int billId = bill.getBillId();
        String billType = bill.getBillType();
        double billAmountWithTax = bill.getBillAmountWithTax();
        String billIssueDate = bill.getBillIssueDate();
        String billDueDate = bill.getBillDueDate();
        String paymentMethod = bill.getPaymentMethod();

        System.out.println("Bill Id: "+billId);
        System.out.println("Bill type: "+billType);
        System.out.println("Bill amount with tax: "+billAmountWithTax);
        System.out.println("Bill issue date: "+billIssueDate);
        System.out.println("Bill due date: "+billDueDate);
        System.out.println("Bill payment method: "+paymentMethod);
        System.out.println("main ended");
    }
}
