class Earth {
	/*static String asia = "Asia";
	static String africa = "Africa";
	static String north = "North America";
	static String south = "South America";
	static String antarctica = "Antarctica";
	static String europe = "Europe";
	static String australia = "Australia";
//  int index = no of Elements(length)-1
 static String continents[] ={asia,africa,north ,south,antarctica,europe,australia};*/

public static void main(String[] earthcontinent){
	String asia = "Asia";
	String africa = "Africa";
	String north = "North America";
	String south = "South America";
	String antarctica = "Antarctica";
	String europe = "Europe";
	String australia = "Australia";
	String continents[] ={asia,africa,north ,south,antarctica,europe,australia};
	System.out.println("main started");
	System.out.println("The Earth continents are ");
	//System.out.println("The Earth continents are "+ continents.length);
	//System.out.println(continents[0] +" "+ continents[1] +" "+ continents[2] +" "+ continents[3] +" "+ continents[4] +" "+ continents[5] +" "+ continents[6]);
	for(String continent : continents ){
	System.out.println(continent);
}
System.out.println("main ended");
}
}