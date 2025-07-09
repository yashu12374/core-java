class Delivery{
	public static void ship(String productName, int quantity, double price){
	System.out.println("Delivery product name " +productName);
	System.out.println("Delivery product quantity is " +quantity);
	System.out.println("Delivery product price is "+price);
	Feedback.collect();
	System.out.println("product delivered");
	}
}