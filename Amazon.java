class Amazon{
	public static void processOrder(String productName, int quantity, double price){
	System.out.println("Amazon recevied the order");
	Seller.packProduct(productName,quantity,price);
	}
	
}