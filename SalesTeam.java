class SalesTeam{
	public static void booking(String buyerName, String propertyType, String address, double price){
	System.out.println("Sales Team process booking system");
	Verification.documents(buyerName,propertyType,address,price);
	
	}
}