class UberEatsRunner{
public static void main(String[] details){
	String foodName ="Paneer Butter Masala";
	double price = UberEats.getOrder(foodName);
	System.out.println("price " + foodName + " is: " +price);
	}
}