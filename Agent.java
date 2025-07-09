class Agent{
	public static void purchase(String vegetable, String quantity){
	System.out.println("Agent is purchasing");
	Broker.brokerage(vegetable,quantity);
	System.out.println("Agent completed purchasing");
	}
}