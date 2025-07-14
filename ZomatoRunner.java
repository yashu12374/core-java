class ZomatoRunner{
public static void main(String[] details){
	String foodName ="Greek Salad";
	double price = Zomato.getOrder(foodName);
	System.out.println("price " + foodName + " is: " +price);
	}
}