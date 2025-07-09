class Executive {
	public static void handle(String consumerName, int age, long phoneNumber){
	System.out.println("Executive handling the issue started");
	SupportTeam.support(consumerName, age, phoneNumber);
	System.out.println("Executive process ended");
}
}