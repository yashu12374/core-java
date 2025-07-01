class Hospital {
	/* static String devi = "Dr Devi Prasad";
	static String sandeep = "Dr Sandeep";
	static String venkataramana = "Dr Venkataramana";
	static String shekar = "Dr Chandrashekar";
	static String ballal = "Dr Sudarshan Ballal";
	static String soma = "Dr Somashekhar";
	static String sheetty = "Dr K.N Sheetty";
	static String raman = "Dr Raman V";
	static String chithra = "Dr Chithra";
	static String golul = "Dr Gokul";
static String doctorNames[] ={devi,sandeep,venkataramana,shekar,ballal,soma,sheetty,raman,chithra,golul};*/

public static void main(String[] doctor){
	String devi = "Dr Devi Prasad";
	String sandeep = "Dr Sandeep";
	String venkataramana = "Dr Venkataramana";
	String shekar = "Dr Chandrashekar";
	String ballal = "Dr Sudarshan Ballal";
	String soma = "Dr Somashekhar";
	String sheetty = "Dr K.N Sheetty";
	String raman = "Dr Raman V";
	String chithra = "Dr Chithra";
	String golul = "Dr Gokul";
	String doctorNames[] = {devi,sandeep,venkataramana,shekar,ballal,soma,sheetty,raman,chithra,golul};
	System.out.println("main started");
	System.out.println("The Hospital docter Names are ");
	//System.out.println("The Hospital docter Names are "+doctorNames.length);
	//System.out.println(doctorNames[0] +" "+ doctorNames[1] +" "+ doctorNames[2] +" "+ doctorNames[3] +" "+ doctorNames[4] +" "+ doctorNames[5] +" "+ doctorNames[6] +" "+ doctorNames[7] +" "+ doctorNames[8] +" "+ doctorNames[9]);
	for(String doctorName : doctorNames){
		System.out.println(doctorName);
	}
	System.out.println("main ended");
	}
}