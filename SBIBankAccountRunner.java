class SBIBankAccountRunner{
	 public static void main(String[] details){
	 boolean isAccountRegistered = SBIBankAccount.registerAccount("Yashaswini","K","Kallesh","16/02/2004","female",7022887988l,"yashukallesh46@gmail.com","D G halli(P) Bhadravathi(T) Shivmoga(D)");
	 System.out.println("Bank Account details "+isAccountRegistered);
	 SBIBankAccount.getAccountDetails();
	 }
}