class SpiceShop {
	/*static String powder = "Turmeric powder";
	static String chili = "Red chili powder";
	static String coriander = "Coriander powder";
	static String cumin = "Cumin Seeds";
	static String seeds = "Mustart Seeds";
	static String black = "Black Pepper";
	static String seed = "Fenugreek seeds";
	static String fennel = "Fennel Seeds";
	static String asafoetida = "Asafoetida";
	static String cloves = "Cloves";
	static String skicks = "Cinnamon Sticks";
	static String caradamom = "Cardamom";
	static String bay = "Bay Leaves";
	static String caram = "Carom Seeds";
	static String dry = "Dry Ginger powder";
static String spices[] = {powder,chili,coriander,cumin,seeds,black,seed,fennel,asafoetida,cloves,skicks,caradamom,bay,caram,dry};*/

public static void main(String[] shoplist){
	String powder = "Turmeric powder";
	String chili = "Red chili powder";
	String coriander = "Coriander powder";
	String cumin = "Cumin Seeds";
	String seeds = "Mustart Seeds";
	String black = "Black Pepper";
	String seed = "Fenugreek seeds";
	String fennel = "Fennel Seeds";
	String asafoetida = "Asafoetida";
	String cloves = "Cloves";
	String skicks = "Cinnamon Sticks";
	String caradamom = "Cardamom";
	String bay = "Bay Leaves";
	String caram = "Carom Seeds";
	String dry = "Dry Ginger powder";
	String spices[] = {powder,chili,coriander,cumin,seeds,black,seed,fennel,asafoetida,cloves,skicks,caradamom,bay,caram,dry};
	System.out.println("main started");
	System.out.println("The Spices names are ");
	//System.out.println("The Spices names are "+ spices.length);
	//	System.out.println(spices[0] +" "+ spices[1] +" "+ spices[2] +" "+ spices[3] +" "+ spices[4] +" "+ spices[5] +" "+ spices[6] +" "+ spices[7] +" "+ spices[8] +" "+ spices[9] +" "+ spices[10] +" "+ spices[11] +" "+ spices[12] +" "+ spices[13] +" "+ spices[14]);
	for(String spice : spices){
		System.out.println(spice);
	}
	System.out.println("main ended");
	}
}

