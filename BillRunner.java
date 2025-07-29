class BillRunner{
	
	public static void main(String a[]){
	System.out.println("main started");
	
	//Bill.planType = "Quaterly Plan";
	//Bill.isBillPaid = false;
	//Bill.billAmountWithTax = 710.00;
	
	   Bill ref = new Bill();
		ref.billId = 1;
		ref.billAmountWithTax = 100.00;
		ref.planType = "Monthly Plan";
		ref.billIssueDate = "02-01-2025";
		ref.paymentMethod = "Online";
		ref.billDueDate = "02-02-2025";
		ref.isTaxInclusive = true;
		ref.isBillPaid = true;
		ref.isBillOverDue = false;
		
		System.out.println("The first Bill is "+ ref.billId);
		System.out.println("The first Bill amount with tax is "+ ref.billAmountWithTax);
		System.out.println("The first Bill plan typeis "+ ref.planType);
		System.out.println("The first Bill issue date is "+ ref.billIssueDate);
		System.out.println("The first Bill payment methodis "+ ref.paymentMethod);
		System.out.println("The first Bill due date is "+ ref.billDueDate);
		System.out.println("The first Bill tax inclusive  is "+ ref.isTaxInclusive);
		System.out.println("The first Bill paid is "+ ref.isBillPaid);
		System.out.println("The first Bill over due is "+ ref.isBillOverDue);
		
		
	 Bill ref1 = new Bill();
		ref1.billId = 2;
		ref1.billAmountWithTax = 250.00;
		ref1.planType = "Quaterly";
		ref1.billIssueDate = "14-03-2025";
		ref1.paymentMethod = "Online";
		ref1.billDueDate = "14-06-2025";
		ref1.isTaxInclusive = true;
		ref1.isBillPaid = true;
		ref1.isBillOverDue = false;
		
		System.out.println("The second Bill is "+ ref1.billId);
		System.out.println("The second Bill amount with tax is "+ ref1.billAmountWithTax);
		System.out.println("The second Bill plan typeis "+ ref1.planType);
		System.out.println("The second Bill issue date is "+ ref1.billIssueDate);
		System.out.println("The second Bill payment methodis "+ ref1.paymentMethod);
		System.out.println("The second Bill due date is "+ ref1.billDueDate);
		System.out.println("The second Bill tax inclusive  is "+ ref1.isTaxInclusive);
		System.out.println("The second Bill paid is "+ ref1.isBillPaid);
		System.out.println("The second Bill over due is "+ ref1.isBillOverDue);
		
	   
	   Bill ref2 = new Bill();
		ref2.billId = 3;
		ref2.billAmountWithTax = 3500.00;
		ref2.planType = "Family Plan";
		ref2.billIssueDate = "20-01-2025";
		ref2.paymentMethod = "Online";
		ref2.billDueDate = "20-03-2025";
		ref2.isTaxInclusive = true;
		ref2.isBillPaid = true;
		ref2.isBillOverDue = false;
		
		System.out.println("The third Bill is "+ ref2.billId);
		System.out.println("The third Bill amount with tax is "+ ref2.billAmountWithTax);
		System.out.println("The third Bill plan typeis "+ ref2.planType);
		System.out.println("The third Bill issue date is "+ ref2.billIssueDate);
		System.out.println("The third Bill payment methodis "+ ref2.paymentMethod);
		System.out.println("The third Bill due date is "+ ref2.billDueDate);
		System.out.println("The third Bill tax inclusive  is "+ ref2.isTaxInclusive);
		System.out.println("The third Bill paid is "+ ref2.isBillPaid);
		System.out.println("The third Bill over due is "+ ref2.isBillOverDue);
		
		Bill ref3 = new Bill();
		ref3.billId = 4;
		ref3.billAmountWithTax = 699.00;
		ref3.planType = " Unlimited Plan";
		ref3.billIssueDate = "08-01-2025";
		ref3.paymentMethod = "Online";
		ref3.billDueDate = "08-02-2025";
		ref3.isTaxInclusive = true;
		ref3.isBillPaid = true;
		ref3.isBillOverDue = false;
		
	    System.out.println("The forth Bill is "+ ref3.billId);
		System.out.println("The forth Bill amount with tax is "+ ref3.billAmountWithTax);
		System.out.println("The forth Bill plan typeis "+ ref3.planType);
		System.out.println("The forth Bill issue date is "+ ref3.billIssueDate);
		System.out.println("The forth Bill payment methodis "+ ref3.paymentMethod);
		System.out.println("The forth Bill due date is "+ ref3.billDueDate);
		System.out.println("The forth Bill tax inclusive  is "+ ref3.isTaxInclusive);
		System.out.println("The forth Bill paid is "+ ref3.isBillPaid);
		System.out.println("The forth Bill over due is "+ ref3.isBillOverDue);
		
		Bill ref4 = new Bill();
		ref4.billId = 5;
		ref4.billAmountWithTax = 6000.00;
		ref4.planType = "Health Insurance Plan";
		ref4.billIssueDate = "12-01-2025";
		ref4.paymentMethod = "Online";
		ref4.billDueDate = "12-06-2025";
		ref4.isTaxInclusive = true;
		ref4.isBillPaid = true;
		ref4.isBillOverDue = false;
		
		System.out.println("The fifth Bill is "+ ref4.billId);
		System.out.println("The fifth Bill amount with tax is "+ ref4.billAmountWithTax);
		System.out.println("The fifth Bill plan typeis "+ ref4.planType);
		System.out.println("The fifth Bill issue date is "+ ref4.billIssueDate);
		System.out.println("The fifth Bill payment methodis "+ ref4.paymentMethod);
		System.out.println("The fifth Bill due date is "+ ref4.billDueDate);
		System.out.println("The fifth Bill tax inclusive  is "+ ref4.isTaxInclusive);
		System.out.println("The fifth Bill paid is "+ ref4.isBillPaid);
		System.out.println("The fifth Bill over due is "+ ref4.isBillOverDue);
		
		Bill ref5 = new Bill();
		ref5.billId = 6;
		ref5.billAmountWithTax = 8000.00;
		ref5.planType = " Term Life Plan";
		ref5.billIssueDate = "30-01-2025";
		ref5.paymentMethod = "Offline";
		ref5.billDueDate = "30-01-2026";
		ref5.isTaxInclusive = true;
		ref5.isBillPaid = true;
		ref5.isBillOverDue = false;
		
		System.out.println("The sixth Bill is "+ ref5.billId);
		System.out.println("The sixth Bill amount with tax is "+ ref5.billAmountWithTax);
		System.out.println("The sixth Bill plan typeis "+ ref5.planType);
		System.out.println("The sixth Bill issue date is "+ ref5.billIssueDate);
		System.out.println("The sixth Bill payment methodis "+ ref5.paymentMethod);
		System.out.println("The sixth Bill due date is "+ ref5.billDueDate);
		System.out.println("The sixth Bill tax inclusive  is "+ ref5.isTaxInclusive);
		System.out.println("The sixth Bill paid is "+ ref5.isBillPaid);
		
		Bill ref6 = new Bill();
		ref6.billId = 7;
		ref6.billAmountWithTax = 2000.00;
		ref6.planType = "Vehicle Insurance Plan";
		ref6.billIssueDate = "01-03-2025";
		ref6.paymentMethod = "Offline";
		ref6.billDueDate = "01-03-2026";
		ref6.isTaxInclusive = true;
		ref6.isBillPaid = false;
		ref6.isBillOverDue = false;
		
		System.out.println("The seventh Bill is "+ ref6.billId);
		System.out.println("The seventh Bill amount with tax is "+ ref6.billAmountWithTax);
		System.out.println("The seventh Bill plan typeis "+ ref6.planType);
		System.out.println("The seventh Bill issue date is "+ ref6.billIssueDate);
		System.out.println("The seventh Bill payment methodis "+ ref6.paymentMethod);
		System.out.println("The seventh Bill due date is "+ ref6.billDueDate);
		System.out.println("The seventh Bill tax inclusive  is "+ ref6.isTaxInclusive);
		System.out.println("The seventh Bill paid is "+ ref6.isBillPaid);
		
	    Bill ref7 = new Bill();
		ref7.billId = 8;
		ref7.billAmountWithTax = 1500.00;
		ref7.planType = "Personal Accident Plan";
		ref7.billIssueDate = "11-03-2025";
		ref7.paymentMethod = "Offline";
		ref7.billDueDate = "11-03-2026";
		ref7.isTaxInclusive = true;
		ref7.isBillPaid = false;
		ref7.isBillOverDue = false;
		
		System.out.println("The eigth Bill is "+ ref7.billId);
		System.out.println("The eigth Bill amount with tax is "+ ref7.billAmountWithTax);
		System.out.println("The eigth Bill plan typeis "+ ref7.planType);
		System.out.println("The eigth Bill issue date is "+ ref7.billIssueDate);
		System.out.println("The eigth Bill payment methodis "+ ref7.paymentMethod);
		System.out.println("The eigth Bill due date is "+ ref7.billDueDate);
		System.out.println("The eigth Bill tax inclusive  is "+ ref7.isTaxInclusive);
		System.out.println("The eigth Bill paid is "+ ref7.isBillPaid);
		
		Bill ref8 = new Bill();
		ref8.billId = 9;
		ref8.billAmountWithTax = 120.00;
		ref8.planType = "Water Bill Plan";
		ref8.billIssueDate = "02-07-2025";
		ref8.paymentMethod = "Offline";
		ref8.billDueDate = "19-07-2025";
		ref8.isTaxInclusive = true;
		ref8.isBillPaid = false;
		ref8.isBillOverDue = false;
		
		System.out.println("The nineth Bill is "+ ref8.billId);
		System.out.println("The nineth Bill amount with tax is "+ ref8.billAmountWithTax);
		System.out.println("The nineth Bill plan typeis "+ ref8.planType);
		System.out.println("The nineth Bill issue date is "+ ref8.billIssueDate);
		System.out.println("The nineth Bill payment methodis "+ ref8.paymentMethod);
		System.out.println("The nineth Bill due date is "+ ref8.billDueDate);
		System.out.println("The nineth Bill tax inclusive  is "+ ref8.isTaxInclusive);
		System.out.println("The nineth Bill paid is "+ ref8.isBillPaid);
		
		Bill ref9 = new Bill();
		ref9.billId = 10;
		ref9.billAmountWithTax = 5000.00;
		ref9.planType = "Monthly Rent Plan";
		ref9.billIssueDate = "05-06-2025";
		ref9.paymentMethod = "Offline";
		ref9.billDueDate = "05-07-2025";
		ref9.isTaxInclusive = true;
		ref9.isBillPaid = false;
		ref9.isBillOverDue = false;
		
		System.out.println("The tenth Bill is "+ ref9.billId);
		System.out.println("The tenth Bill amount with tax is "+ ref9.billAmountWithTax);
		System.out.println("The tenth Bill plan typeis "+ ref9.planType);
		System.out.println("The tenth Bill issue date is "+ ref9.billIssueDate);
		System.out.println("The tenth Bill payment methodis "+ ref9.paymentMethod);
		System.out.println("The tenth Bill due date is "+ ref9.billDueDate);
		System.out.println("The tenth Bill tax inclusive  is "+ ref9.isTaxInclusive);
		System.out.println("The tenth Bill paid is "+ ref9.isBillPaid);
		
		Bill ref10 = new Bill();
		ref10.billId = 11;
		ref10.billAmountWithTax = 999.00;
		ref10.planType = "Monthly Metro Pass Plan";
		ref10.billIssueDate = "17-06-2025";
		ref10.paymentMethod = "Online";
		ref10.billDueDate = "17-07-2025";
		ref10.isTaxInclusive = true;
		ref10.isBillPaid = true;
		ref10.isBillOverDue = false;
		
		System.out.println("The eleventh Bill is "+ ref10.billId);
		System.out.println("The eleventh Bill amount with tax is "+ ref10.billAmountWithTax);
		System.out.println("The eleventh Bill plan typeis "+ ref10.planType);
		System.out.println("The eleventh Bill issue date is "+ ref10.billIssueDate);
		System.out.println("The eleventh Bill payment methodis "+ ref10.paymentMethod);
		System.out.println("The eleventh Bill due date is "+ ref10.billDueDate);
		System.out.println("The eleventh Bill tax inclusive  is "+ ref10.isTaxInclusive);
		System.out.println("The eleventh Bill paid is "+ ref10.isBillPaid);
		
		Bill ref11 = new Bill();
		ref11.billId = 12;
		ref11.billAmountWithTax = 130.00;
		ref11.planType = "Cloud Storage Plan";
		ref11.billIssueDate = "11-06-2025";
		ref11.paymentMethod = "Online";
		ref11.billDueDate = "11-07-2025";
		ref11.isTaxInclusive = true;
		ref11.isBillPaid = true;
		ref11.isBillOverDue = false;
		
		System.out.println("The twelfth Bill is "+ ref11.billId);
		System.out.println("The twelfth Bill amount with tax is "+ ref11.billAmountWithTax);
		System.out.println("The twelfth Bill plan typeis "+ ref11.planType);
		System.out.println("The twelfth Bill issue date is "+ ref11.billIssueDate);
		System.out.println("The twelfth Bill payment methodis "+ ref11.paymentMethod);
		System.out.println("The twelfth Bill due date is "+ ref11.billDueDate);
		System.out.println("The twelfth Bill tax inclusive  is "+ ref11.isTaxInclusive);
		System.out.println("The twelfth Bill paid is "+ ref11.isBillPaid);
		
		Bill ref12 = new Bill();
		ref12.billId = 13;
		ref12.billAmountWithTax = 280.00;
		ref12.planType = "Kannada Smart Pack";
		ref12.billIssueDate = "19-06-2025";
		ref12.paymentMethod = "Online";
		ref12.billDueDate = "19-07-2025";
		ref12.isTaxInclusive = true;
		ref12.isBillPaid = true;
		ref12.isBillOverDue = false;
		
		System.out.println("The thirteenth Bill is "+ ref12.billId);
		System.out.println("The thirteenth Bill amount with tax is "+ ref12.billAmountWithTax);
		System.out.println("The thirteenth Bill plan typeis "+ ref12.planType);
		System.out.println("The thirteenth Bill issue date is "+ ref12.billIssueDate);
		System.out.println("The thirteenth Bill payment methodis "+ ref12.paymentMethod);
		System.out.println("The thirteenth Bill due date is "+ ref12.billDueDate);
		System.out.println("The thirteenth Bill tax inclusive  is "+ ref12.isTaxInclusive);
		System.out.println("The thirteenth Bill paid is "+ ref12.isBillPaid);
		
		Bill ref13 = new Bill();
		ref13.billId = 14;
		ref13.billAmountWithTax = 3999.00;
		ref13.planType = "DTH Annual Super Saver Plan";
		ref13.billIssueDate = "14-02-2025";
		ref13.paymentMethod = "Online";
		ref13.billDueDate = "14-02-2026";
		ref13.isTaxInclusive = true;
		ref13.isBillPaid = true;
		ref13.isBillOverDue = false;
		
		System.out.println("The fourteenth Bill is "+ ref13.billId);
		System.out.println("The fourteenth Bill amount with tax is "+ ref13.billAmountWithTax);
		System.out.println("The fourteenth Bill plan typeis "+ ref13.planType);
		System.out.println("The fourteenth Bill issue date is "+ ref13.billIssueDate);
		System.out.println("The fourteenth Bill payment methodis "+ ref13.paymentMethod);
		System.out.println("The fourteenth Bill due date is "+ ref13.billDueDate);
		System.out.println("The fourteenth Bill tax inclusive  is "+ ref13.isTaxInclusive);
		System.out.println("The fourteenth Bill paid is "+ ref13.isBillPaid);
		
		Bill ref14 = new Bill();
		ref14.billId = 15;
		ref14.billAmountWithTax = 3999.00;
		ref14.planType = "DTH Annual Super Saver Plan";
		ref14.billIssueDate = "14-02-2025";
		ref14.paymentMethod = "Online";
		ref14.billDueDate = "14-02-2026";
		ref14.isTaxInclusive = true;
		ref14.isBillPaid = true;
		ref14.isBillOverDue = false;
		
		System.out.println("The fifteenth Bill is "+ ref14.billId);
		System.out.println("The fifteenth Bill amount with tax is "+ ref14.billAmountWithTax);
		System.out.println("The fifteenth Bill plan typeis "+ ref14.planType);
		System.out.println("The fifteenth Bill issue date is "+ ref14.billIssueDate);
		System.out.println("The fifteenth Bill payment methodis "+ ref14.paymentMethod);
		System.out.println("The fifteenth Bill due date is "+ ref14.billDueDate);
		System.out.println("The fifteenth Bill tax inclusive  is "+ ref14.isTaxInclusive);
		System.out.println("The fifteenth Bill paid is "+ ref14.isBillPaid);
		
		Bill ref15 = new Bill();
		ref15.billId = 16;
		ref15.billAmountWithTax = 11220.00;
		ref15.planType = "Car Monthly EMI";
		ref15.billIssueDate = "15-02-2025";
		ref15.paymentMethod = "Online";
		ref15.billDueDate = "15-03-2025";
		ref15.isTaxInclusive = true;
		ref15.isBillPaid = true;
		ref15.isBillOverDue = false;
		
		System.out.println("The sixteenth Bill is "+ ref15.billId);
		System.out.println("The sixteenth Bill amount with tax is "+ ref15.billAmountWithTax);
		System.out.println("The sixteenth Bill plan typeis "+ ref15.planType);
		System.out.println("The sixteenth Bill issue date is "+ ref15.billIssueDate);
		System.out.println("The sixteenth Bill payment methodis "+ ref15.paymentMethod);
		System.out.println("The sixteenth Bill due date is "+ ref15.billDueDate);
		System.out.println("The sixteenth Bill tax inclusive  is "+ ref15.isTaxInclusive);
		System.out.println("The sixteenth Bill paid is "+ ref15.isBillPaid);
		
		Bill ref16 = new Bill();
		ref16.billId = 17;
		ref16.billAmountWithTax = 999.00;
		ref16.planType = "Monthly Gym Plan";
		ref16.billIssueDate = "22-02-2025";
		ref16.paymentMethod = "Online";
		ref16.billDueDate = "22-03-2025";
		ref16.isTaxInclusive = true;
		ref16.isBillPaid = true;
		ref16.isBillOverDue = false;
		
		System.out.println("The seventeenth Bill is "+ ref16.billId);
		System.out.println("The seventeenth Bill amount with tax is "+ ref16.billAmountWithTax);
		System.out.println("The seventeenth Bill plan typeis "+ ref16.planType);
		System.out.println("The seventeenth Bill issue date is "+ ref16.billIssueDate);
		System.out.println("The seventeenth Bill payment methodis "+ ref16.paymentMethod);
		System.out.println("The seventeenth Bill due date is "+ ref16.billDueDate);
		System.out.println("The seventeenth Bill tax inclusive  is "+ ref16.isTaxInclusive);
		System.out.println("The seventeenth Bill paid is "+ ref16.isBillPaid);
		
		Bill ref17 = new Bill();
		ref17.billId = 18;
		ref17.billAmountWithTax = 799.00;
		ref17.planType = "Unlimited Data Plan	";
		ref17.billIssueDate = "25-02-2025";
		ref17.paymentMethod = "Online";
		ref17.billDueDate = "25-03-2025";
		ref17.isTaxInclusive = true;
		ref17.isBillPaid = true;
		ref17.isBillOverDue = false;
		
		System.out.println("The eighteenth Bill is "+ ref17.billId);
		System.out.println("The eighteenth Bill amount with tax is "+ ref17.billAmountWithTax);
		System.out.println("The eighteenth Bill plan typeis "+ ref17.planType);
		System.out.println("The eighteenth Bill issue date is "+ ref17.billIssueDate);
		System.out.println("The eighteenth Bill payment methodis "+ ref17.paymentMethod);
		System.out.println("The eighteenth Bill due date is "+ ref17.billDueDate);
		System.out.println("The eighteenth Bill tax inclusive  is "+ ref17.isTaxInclusive);
		System.out.println("The eighteenth Bill paid is "+ ref17.isBillPaid);
		
		Bill ref18 = new Bill();
		ref18.billId = 19;
		ref18.billAmountWithTax = 199.00;
		ref18.planType = "Netflix Basic Plan";
		ref18.billIssueDate = "28-02-2025";
		ref18.paymentMethod = "Online";
		ref18.billDueDate = "28-03-2025";
		ref18.isTaxInclusive = true;
		ref18.isBillPaid = true;
		ref18.isBillOverDue = false;
		
		System.out.println("The nineteenth Bill is "+ ref18.billId);
		System.out.println("The nineteenth Bill amount with tax is "+ ref18.billAmountWithTax);
		System.out.println("The nineteenth Bill plan typeis "+ ref18.planType);
		System.out.println("The nineteenth Bill issue date is "+ ref18.billIssueDate);
		System.out.println("The nineteenth Bill payment methodis "+ ref18.paymentMethod);
		System.out.println("The nineteenth Bill due date is "+ ref18.billDueDate);
		System.out.println("The nineteenth Bill tax inclusive  is "+ ref18.isTaxInclusive);
		System.out.println("The nineteenth Bill paid is "+ ref18.isBillPaid);
	
	    Bill ref19 = new Bill();
		ref19.billId = 19;
		ref19.billAmountWithTax = 1999.00;
		ref19.planType = "Amazon Prime Plan";
		ref19.billIssueDate = "28-02-2025";
		ref19.paymentMethod = "Online";
		ref19.billDueDate = "28-02-2026";
		ref19.isTaxInclusive = true;
		ref19.isBillPaid = true;
		ref19.isBillOverDue = false;
		
		System.out.println("The twentieth Bill is "+ ref19.billId);
		System.out.println("The twentieth Bill amount with tax is "+ ref19.billAmountWithTax);
		System.out.println("The twentieth Bill plan typeis "+ ref19.planType);
		System.out.println("The twentieth Bill issue date is "+ ref19.billIssueDate);
		System.out.println("The twentieth Bill payment methodis "+ ref19.paymentMethod);
		System.out.println("The twentieth Bill due date is "+ ref19.billDueDate);
		System.out.println("The twentieth Bill tax inclusive  is "+ ref19.isTaxInclusive);
		System.out.println("The twentieth Bill paid is "+ ref19.isBillPaid);
	
		System.out.println("main ended");
	}
}	