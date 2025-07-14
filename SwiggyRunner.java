class SwiggyRunner{
	public static void main(String[] details){
	String foodName ="Finger Fish";
	double price = Swiggy.gettakeOrder(foodName);
	System.out.println("price " + foodName + " is: " +price);
	}
}