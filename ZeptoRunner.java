class ZeptoRunner{
public static void main(String[] details){
	String orderName ="Watermelon";
	double price = Zepto.getZeptoOrder(orderName);
	System.out.println("price " + orderName + " is: " +price);
	}
}