class Bangalore {
	/*static String one = "Koramangala";
	static String two = "Navrang";
	static String three = "Manjunath Nagar";
static String aresNames[] ={one,two,three};*/

public static void main(String[] area){
	String one = "Koramangala";
	String two = "Navrang";
	String three = "Manjunath Nagar";
	String aresNames[] = {one,two,three};
	System.out.println("main started");
	System.out.println("Bangalore area names are ");
	//System.out.println("Bangalore area names are " +aresNames);
	//System.out.println(aresNames[0] +" "+ aresNames[1]);
	for(String aresName : aresNames){
		System.out.println(aresName);
	}
	System.out.println("main ended");
}
 }