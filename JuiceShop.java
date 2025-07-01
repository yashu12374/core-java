class JuiceShop {
	/*static String orange = "Orange Juice";
	static String apple = "Apple Juice";
	static String grape = "Grape Juice";
	static String pipeapple = "Pineapple Juice";
	static String water = "Watermelom Juice";
	static String mango = "Mango Juice";
	static String pomegranate = "Pomegranate Juice";
	static String lemon = "Lemon Juice";
	static String carrot = "Carrot Juice";
	static String beetroot = "Beetroot Juice";
	static String mosambi = "Mosambi Juice";
	static amla = "Amla Juice";
	static String papaya = "Papaya Juice";
	static String cucumber ="Cucumber Juice";
	static String mixed = "Mixed Fruit Juice";
static String juices[] ={orange,apple,grape,pipeapple,water,mango,pomegranate,lemon,carrot,beetroot,mosambi,amla,papaya,cucumber,mixed};*/

public static void main(String[] juicelist){
	String orange = "Orange Juice";
	String apple = "Apple Juice";
	String grape = "Grape Juice";
	String pipeapple = "Pineapple Juice";
	String water = "Watermelom Juice";
	String mango = "Mango Juice";
	String pomegranate = "Pomegranate Juice";
	String lemon = "Lemon Juice";
	String carrot = "Carrot Juice";
	String beetroot = "Beetroot Juice";
	String mosambi = "Mosambi Juice";
	String amla = "Amla Juice";
	String papaya = "Papaya Juice";
	String cucumber ="Cucumber Juice";
	String mixed = "Mixed Fruit Juice";
	String juices[] ={orange,apple,grape,pipeapple,water,mango,pomegranate,lemon,carrot,beetroot,mosambi,amla,papaya,cucumber,mixed};
	System.out.println("main started");
	System.out.println("The name of Juices are ");
	//System.out.println("The name of Juices are "+juices.length);
	//System.out.println(juices[0] +" "+ juices[1] +" "+ juices[2] +" "+ juices[3] +" "+ juices[4] +" "+ juices[5] +" "+ juices[6] +" "+ juices[7] +" "+ juices[8] +" "+ juices[9] +" "+ juices[10] +" "+ juices[11] +" "+ juices[12] +" "+ juices[13] +" "+ juices[14]);
	for(String juice : juices){
	System.out.println(juice);
}
System.out.println("main ended");
}
}