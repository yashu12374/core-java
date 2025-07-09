class Shop{
	public static void sell(String vegetable, String quantity){
	System.out.println("Shop is selling");
	Agent.purchase(vegetable,quantity);
	System.out.println("Shop completed sale");
	}
}