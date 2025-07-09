class Buyer{
	public static void bookProperty(String buyerName, String propertyType, String address, double price){
	System.out.println("Buyer to book a property");
	SalesTeam.booking(buyerName,propertyType,address,price);
	}
}