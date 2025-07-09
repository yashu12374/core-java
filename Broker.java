class Broker{
	public static void brokerage(String vegetable, String quantity){
	System.out.println("Broker handling brokerage");
	Farmers.farm(vegetable,quantity);
	System.out.println("Broker completed brokerage");
	}
}