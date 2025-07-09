class Seller{
	public static void packProduct(String productName, int quantity, double price){
	System.out.println("seller is packing ");
	Delivery.ship(productName,quantity,price);

	}
}