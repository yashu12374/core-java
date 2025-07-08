class BankAccount{

public static void debit(double amount){
			System.out.println("Debit started");
			boolean check = amount < 100.00;
			if(check){
			   BankAccountRunner.balance = BankAccountRunner.balance - amount;
				System.out.println("The Balance amount is "+BankAccountRunner.balance);
			}else{
				System.out.println("debit amount is lesserthen zero");
			}
				System.out.println("Debit ended");
}
		public static void credit(double amount){
			System.out.println("Credit started");
			boolean check = amount >= 100.00;
			if(check){
			BankAccountRunner.balance = BankAccountRunner.balance + amount;
			System.out.println("The current balance is "+BankAccountRunner.balance);
			}else{
				System.out.println("credit amount is greterthen zero");
			}
			System.out.println("Credit ended");
			return;
}
}