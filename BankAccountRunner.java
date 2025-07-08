class BankAccountRunner{
static double balance;
	
	public static void main(String[] accounts){
		
		System.out.println("main started");
		balance = 0.00;
		//methodName();
		BankAccount.credit(400.00);
		
		
		BankAccount.debit(500.00);
		
		
		System.out.println("main ended");

		}

}