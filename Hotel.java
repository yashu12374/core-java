class Hotel {
	/*static String one = "Palav";
	static String two = "Gobi";
	static String three = "Curd Rice";
	static String four = "lemon Rice"
	static String five = "Tomato Rice";
	static String six = "Veg Biryani";
	static String seven = "Veg Fried Rice";
	static String eight = "Vegetable Kurma";
	static String nine = "Jeera Rice";
	static String ten = "French Fries";
	static String eleven = "Pani puri";
	static String twelve = "MasalPuri";
	static String thirteen = "DalPuri";
	static String fourteen = "SavePuri";
	static String fifteen = "Rotti";
	static String sixteen = "Gulab Jamun";
	static String seventeen = "Tandoori Roti";
	static String eighteen = "Palak Gobi";
	static String nineteen = "Panner Gobi";
	static String twenty = "Paneer Butter masala";
	static String twentyone = "Veg Roll";
	static String twentytwo = "Masal Dosa";
	static String twentythree = "Mix Veg Curry";
	static String twentyfour = "Puri";
	static String twentyfive = "Onion Dosa"
static String menus[] = {one,two,three,four,five,six,seven,eight,nine,ten,eleven,twelve,thirteen,fourteen,fifteen,sixteen.seventeen,eighteen,nineteen,twenty,twentyone,twentytwo,twentythree,twentyfour,twentyfive};*/

public static void main(String[] hotelmenu){
	String one = "Palav";
	String two = "Gobi";
	String three = "Curd Rice";
	String four = "lemon Rice";
	String five = "Tomato Rice";
	String six = "Veg Biryani";
	String seven = "Veg Fried Rice";
	String eight = "Vegetable Kurma";
	String nine = "Jeera Rice";
	String ten = "French Fries";
	String eleven = "Pani puri";
	String twelve = "MasalPuri";
	String thirteen = "DalPuri";
	String fourteen = "SavePuri";
	String fifteen = "Rotti";
	String sixteen = "Gulab Jamun";
	String seventeen = "Tandoori Roti";
	String eighteen = "Palak Gobi";
	String nineteen = "Panner Gobi";
	String twenty = "Paneer Butter masala";
	String twentyone = "Veg Roll";
	String twentytwo = "Masal Dosa";
	String twentythree = "Mix Veg Curry";
	String twentyfour = "Puri";
	String twentyfive = "Onion Dosa";
	String menus[] ={one,two,three,four,five,six,seven,eight,nine,ten,eleven,twelve,thirteen,fourteen,fifteen,sixteen,seventeen,eighteen,nineteen,twenty,twentyone,twentytwo,twentythree,twentyfour,twentyfive};
	System.out.println("main started");
	System.out.println("The Hotel menus are ");
	System.out.println("The Hotel menus are "+ menus.length);
//System.out.println(menus[0] +" "+ menus[1] +" "+ menus[2] +" "+ menus[3] +" "+ menus[4] +" "+ menus[5] +" "+ menus[6] +" "+ menus[7] +" "+ menus[8] +" "+ menus[9] +" "+ menus[10] +" "+ menus[11] +" "+ menus[12] +" "+ menus[13] +" "+ menus[14] +" "+ menus[15] +" "+ menus[16] +" "+ menus[17] +" "+ menus[18] +" "+ menus[19] +" "+ menus[20] +" "+ menus[21] +" "+ menus[22] +" "+ menus[23] +" "+ menus[24]);

for(String menu : menus){
	System.out.println(menu);
}
System.out.println("main ended");
}
}