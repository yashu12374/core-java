class TelegramAccountRunner {
	public static void main(String[] details) {
		boolean isCreated = TelegramAccount.registerAccount("Yashaswini", "K", "2000-01-01", "Female", 9591268523L, "yashu123", "hiii");
		
		System.out.println("Telegram account create: "+isCreated);
		TelegramAccount.getAccountDetails();
	}
}
