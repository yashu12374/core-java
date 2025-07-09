class AmazonRunner{
	public static void main(String[] details){
	System.out.println("main started");
	 String productName = "Bluetooth";
	 
	 Client.placeOrder(productName, 1, 1999.99);
	 
	System.out.println("main ended");
	}
}