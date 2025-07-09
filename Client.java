class Client{
	public static void placeOrder(String productName, int quntity,double price){
	System.out.println("Customer is placing order  ");
	Amazon.processOrder(productName,quntity,price);

	}
}