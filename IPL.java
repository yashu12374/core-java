class IPL{
	/*static String one = "RCB";
	static String two = "CSK";
	static String three = "MI";
	static String four = "KKR";
	static String five = "DC";
	static String six = "SRH";
	static String seven = "RR";
	static String eight = "PBKS";
	static String nine = "NSG";
	static String ten = "GT";
static String teams[] = {one,two,three,four,five,six,seven,eight,nine,ten};*/

public static void main(String[] team){
	String one = "RCB";
	String two = "CSK";
	String three = "MI";
	String four = "KKR";
	String five = "DC";
	String six = "SRH";
	String seven = "RR";
	String eight = "PBKS";
	String nine = "NSG";
	String ten = "GT";
	String teams[] = {one,two,three,four,five,six,seven,eight,nine,ten};
	System.out.println("main started");
	System.out.println("The IPL teams are ");
	//System.out.println("The IPL teams are " +teams.length);
	// System.out.println(teams[0] +" "+ teams[1] +" "+ teams[2] +" "+ teams[3] +" "+ teams[4] +" "+ teams[5] +" "+ teams[6] +" "+ teams[7] +" "+ teams[8] +" "+ teams[9]);


	// looping structure

	for(String teamName  : teams){
		System.out.println(teamName);
	}
	System.out.println("main Ended");
}
}