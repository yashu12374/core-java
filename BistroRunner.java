class BistroRunner{
public static void main(String[] details){
	String foodName ="Gobi Manchurian";
	double price = Bistro.getBistroOrder(foodName);
	System.out.println("price " + foodName + " is: " +price);
	}
}