class CustomerRunner{
	public static void main(String[] details){
	System.out.println("main started");
	String vegetable = "Tomato";
	String quantity = "25 1kg";
	Customer.buy(vegetable,quantity);
	System.out.println("main ended");
	}
}