class ChocolateRunner{
	public static void main(String type[]){
		
		System.out.println("main started");
	
	String ingredients1[] = {"Sugar","Milk","Cocoa Butter"};
	String ingredients2[] = {"Sugar","Dry","Milk","Butter"};
	
	Chocolate chocolate = new Chocolate(12,"Kit Kat",ingredients1,50.00,"Kit",20);
	/*chocolate.chocolateId = 12;
	chocolate.chocolateName = "Kit Cat";
	chocolate.ingredients = ingredients1;
	chocolate.price = 50.00;
	chocolate.brandName = "Kit Cat";
	chocolate.quantityIngrm = 20;*/
	
	chocolate.getChocolateInfo();
	
	Chocolate chocolate1 = new Chocolate(15,"Dairy Milk",ingredients2,120.00,"Chocolate Bar",50);
	chocolate1.getChocolateInfo();
	
	/*Chocolate chocolate2 = new Chocolate("Eclairs");
	chocolate2.getChocolateInfo();*/
	
	
	System.out.println("main ended");
	}
}