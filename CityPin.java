class CityPin{
	/*static String bengalure = "Bengaluru - 560001";
	static String mysuru = "Mysuru - 570001";
	static String mangaluru = "Mangaluru - 575001";
	static String hubballi = "Hubballi - 580020";
	static String dharwad = "Dharwad - 580001";
	static String belagavi = "Belagavi - 590001";
	static String shivmoga = "Shivmoga - 577201";
	static String tumakuru = "Tumakuru - 572101";
	static String ballari = "Tumakuru - 572101";
	static String davangere = "Davangere - 511001";
	static String hassan = "Hassan - 573201";
	static String udupi = "Udupi - 576101";
	static String chikkamagaluru = "Chikkamagaluru - 577101";
	static String bashyam = "Bashyam Circle - 560010";
static String pinCodes[] = {bengalure,mysuru,mangaluru,hubballi,dharwad,belagavi,shivmoga,tumakuru,ballari,davangere,hassan,udupi,chikkamagaluru,bashyam};*/

public static void main(String[] codes){
	String bengalure = "Bengaluru - 560001";
	String mysuru = "Mysuru - 570001";
	String mangaluru = "Mangaluru - 575001";
	String hubballi = "Hubballi - 580020";
	String dharwad = "Dharwad - 580001";
	String belagavi = "Belagavi - 590001";
	String shivmoga = "Shivmoga - 577201";
	String tumakuru = "Tumakuru - 572101";
	String ballari = "Tumakuru - 572101";
	String davangere = "Davangere - 511001";
	String hassan = "Hassan - 573201";
	String udupi = "Udupi - 576101";
	String chikkamagaluru = "Chikkamagaluru - 577101";
	String bashyam = "Bashyam Circle - 560010";
	String pinCodes[] = {bengalure,mysuru,mangaluru,hubballi,dharwad,belagavi,shivmoga,tumakuru,ballari,davangere,hassan,udupi,chikkamagaluru,bashyam};
	System.out.println("main started");
	System.out.println("The City Pin Codes are ");
	//System.out.println("The City Pin Codes are "+ pinCodes.length);
	//System.out.println(pinCodes[0] +" "+ pinCodes[1] +" "+ pinCodes[2] +" "+ pinCodes[3] +" "+ pinCodes[4] +" "+ pinCodes[5] +" "+ pinCodes[6] +" "+ pinCodes[7] +" "+ pinCodes[8] +" "+ pinCodes[9] +" "+ pinCodes[10] +" "+ pinCodes[11] +" "+ pinCodes[12]);
	for(String pinCode : pinCodes){
		System.out.println(pinCode);
	}
	System.out.println("main ended");
	}
}