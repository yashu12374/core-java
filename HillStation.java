class HillStation {
	/*static String one = "The serai chikkamagaluru";
	static String two = "Mullayanagiri chikkamagaluru";
	static String three = "Nandi Hills Bengaluru";
	static String four = "Coorg Wilderness resort Madikeri";
	static String five = "Kabbinakad Coorg";
	static String six = "Kemmanagundi";
	static String seven = "Agumbe";
static String resorts[] ={one,two,three,four,five,six,seven};*/

public static void main(String[] resortlist){
	String one = "The serai chikkamagaluru";
	String two = "Mullayanagiri chikkamagaluru";
	String three = "Nandi Hills Bengaluru";
	String four = "Coorg Wilderness resort Madikeri";
	String five = "Kabbinakad Coorg";
	String six = "Kemmanagundi";
	String seven = "Agumbe";
	String resorts[] ={one,two,three,four,five,six,seven};
	System.out.println("main started");
	System.out.println("resorts names are ");
	//System.out.println("resorts names are "+ resorts.length);
	//System.out.println(resorts[0] +" "+ resorts[1] +" "+ resorts[2] +" "+ resorts[3] +" "+ resorts[4] +" "+ resorts[5] +" "+ resorts[6]);
	for(String resort : resorts ){
		System.out.println(resort);
	}
	System.out.println("main ended");
	}
}