class Registration{
	public static void prepareDocuments(String buyerName, String propertyType, String address, double price){
	System.out.println("Registration for the property buyername: "+buyerName);
	System.out.println("Registration for the property Type: "+propertyType);
	System.out.println("Registration for the property address: "+ address);
	System.out.println("Registration for the property price: "+price);
	Records.bookingInfo();
	System.out.println("Registration completed");
	}
}