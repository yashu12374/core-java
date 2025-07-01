class PavitraCollections {
	/*static String saree = "Saree";
	static String new = "New Trends";
	static String t = "T-shirts";
	static String hi = "Hi Fashion";
	static String kurti = "Kurti";
	static String gown = "Gowns";
	static String leggings ="Leggings";
	static String jacket = "Jackets";
	static String coats = "Coats";
	static String shirt = "Shirts";
static String brands[] ={saree,new,t,hi,kurti,gown,leggings,jacket,coats,shirt};*/

public static void main(String[] brandCollections){
	String saree = "Saree";
	String trends = "New Trends";
	String t = "T-shirts";
	String hi = "Hi Fashion";
	String kurti = "Kurti";
	String gown = "Gowns";
	String leggings ="Leggings";
	String jacket = "Jackets";
	String coats = "Coats";
	String shirt = "Shirts";
	String brands[] = {saree,trends,t,hi,kurti,gown,leggings,jacket,coats,shirt};
	System.out.println("main started");
	System.out.println("PavithraCollection Brands names ares ");
	//System.out.println(brands[0] +" "+ brands[1] +" "+ brands[2] +" "+ brands[3] +" "+ brands[4] +" "+ brands[5] +" "+ brands[6] +" "+ brands[7] +" "+ brands[8] +" "+ brands[9]);
	  for(String brand : brands){
		System.out.println(brand);
	}
	System.out.println("main ended");
	}
}