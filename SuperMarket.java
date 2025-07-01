class SuperMarket {
	/*static String vanilla = "Vanilla";
	static String chocolate = "Chocolate Fudge";
	static String strawberry = "Strawberry";
	static String butter = "Buttercotch";
	static String mango = "Mango";
	static String pineapple = "Pineapple";
	static String black = "Black Current";
	static String pista = "Kesar Pista";
	static String blue = "Blueberry";
	static String choco = "Vanilla choco Ripple";
static String iceCreams[] ={vanilla,chocolate,strawberry,butter,mango,pineapple,black,pista,blue,choco};
String fogga = "Fogga Scent";
	static String vita = "Bella vita organic";
	static String engage = "Engage L'amante";
	static String axe = "Axe Signature";
	static String bright = "Versace Bright Crystal";
	static String cool = "Davidoff Cool Water";
	static String gucci = "Gucci Bloom";
	static String ck = "CK One";
	static String dior = "Dior Sauvage";
	static String nel = "chNEL nO.5";
static String perfumes[] = {fogga,vita,engage,axe,bright,cool,gucci,ck,dior,nel };
	static String rice = "Rice";
	static String dal = "Toor Dal";
	static String surag = "Surag";
	static String salt = "Salt";
	static String oil = "Cooking oil";
	static String powder = "Turmeric Powder";
	static String red = "Red Chili Powder";
	static String tea = "Tea Powder";
	static String rava = "Rava";
	static String tamarind = "Tamarind";
static String groceries[] = {rice,dal,surag,salt,oil,powder,red,tea,rava,tamarind};
	static String one = "Foundation";
	static String two = "Compact powder";
	static String three = "Lipstick";
	static String four = "Kajal";
	static String five = "Eyeliner";
	static String six = "Mascara";
	static String seven = "Blush";
	static String eight = "Makeup Primer";
	static String nine = "Lip Balm";
	static String ten = "Makeup Remover";
static String cosmetics[] = {one,two,three,four,five,six,seven,eight,nine,ten}; */

public static void main(String[] products){
	String vanilla = "Vanilla";
	String chocolate = "Chocolate Fudge";
	String strawberry = "Strawberry";
	String butter = "Buttercotch";
	String mango = "Mango";
	String pineapple = "Pineapple";
	String black = "Black Current";
	String pista = "Kesar Pista";
	String blue = "Blueberry";
	String choco = "Vanilla choco Ripple";
	String iceCreams[] = {vanilla,chocolate,strawberry,butter,mango,pineapple,black,pista,blue,choco};
	String fogga = "Fogga Scent";
	String vita = "Bella vita organic";
	String engage = "Engage L'amante";
	String axe = "Axe Signature";
	String bright = "Versace Bright Crystal";
	String cool = "Davidoff Cool Water";
	String gucci = "Gucci Bloom";
	String ck = "CK One";
	String dior = "Dior Sauvage";
	String nel = "chNEL nO.5";
	String perfumes[] = {fogga,vita,engage,axe,bright,cool,gucci,ck,dior,nel};
	String rice = "Rice";
	String dal = "Toor Dal";
	String surag = "Surag";
	String salt = "Salt";
	String oil = "Cooking oil";
	String powder = "Turmeric Powder";
	String red = "Red Chili Powder";
	String tea = "Tea Powder";
	String rava = "Rava";
	String tamarind = "Tamarind";
	String groceries[] = {rice,dal,surag,salt,oil,powder,red,tea,rava,tamarind};
	String one = "Foundation";
	String two = "Compact powder";
	String three = "Lipstick";
	String four = "Kajal";
	String five = "Eyeliner";
	String six = "Mascara";
	String seven = "Blush";
	String eight = "Makeup Primer";
	String nine = "Lip Balm";
	String ten = "Makeup Remover";
	String cosmetics[] = {one,two,three,four,five,six,seven,eight,nine,ten};
	System.out.println("main started");
	
System.out.println("The super market iceCreams are ");
//System.out.println("The super market iceCreams are " + iceCreams.length);
//System.out.println(iceCreams[0] +" "+ iceCreams[1] +" "+ iceCreams[2] +" "+ iceCreams[3] +" "+ iceCreams[4] +" "+ iceCreams[5] +" "+ iceCreams[6] +" "+ iceCreams[7] +" "+ iceCreams[8] +" "+ iceCreams[9]);
for(String iceCream : iceCreams){
	System.out.println(iceCream);
}
System.out.println("The super market perfumes are ");
//System.out.println("The super market perfumes are " + perfumes.length);
//System.out.println(perfumes[0] +" "+ perfumes[1] +" "+ perfumes[2] +" "+ perfumes[3] +" "+ perfumes[4] +" "+ perfumes[5] +" "+ perfumes[6] +" "+ perfumes[7] +" "+ perfumes[8] +" "+ perfumes[9]);
for(String perfume : perfumes){
	System.out.println(perfume);
}
System.out.println("The super market groceries are ");
//System.out.println("The super market groceries are " + groceries.length);
//System.out.println(groceries[0] +" "+ groceries[1] +" "+ groceries[2] +" "+ groceries[3] +" "+ groceries[4] +" "+ groceries[5] +" "+ groceries[6] +" "+ groceries[7] +" "+ groceries[8] +" "+ groceries[9]);
for(String grocerie : groceries){
	System.out.println(grocerie);
}
System.out.println("The super market cosmetics are ");
//System.out.println("The super market cosmetics are " + cosmetics.length);
//System.out.println(cosmetics[0] +" "+ cosmetics[1] +" "+ cosmetics[2] +" "+ cosmetics[3] +" "+ cosmetics[4] +" "+ cosmetics[5] +" "+ cosmetics[6] +" "+ cosmetics[7] +" "+ cosmetics[8] +" "+ cosmetics[9]);
for(String cosmetic : cosmetics){
	System.out.println(cosmetic);
}
System.out.println("main ended");
}
}