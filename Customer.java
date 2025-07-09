class Customer{
	public static void buy(String vegetable, String quantity){
	System.out.println("Customer is buying");
	Shop.sell(vegetable,quantity);
	System.out.println("Customer finished buying");
	}
}