class Chocolate{
	
	int chocolateId;
	String chocolateName;
	String ingredients[];
	double price;
	String brandName;
	int quantityIngrm;
	
	Chocolate(){
		
	}
	Chocolate(int chocolateId,String chocolateName){
		this.chocolateId = chocolateId;
		this.chocolateName = chocolateName;
		}
	Chocolate(String ingredients[],double price){
		this.ingredients = ingredients;
		this.price = price;
	}
	Chocolate(String brandName,int quantityIngrm){
		this.brandName = brandName;
		this.quantityIngrm = quantityIngrm;
	}
	
	public void getChocolateInfo(){
	
	System.out.println("The chocolateId is "+chocolateId);
	System.out.println("The chocolateName is "+chocolateName);
	System.out.println("Ingredients for " + chocolateName + "are");
	for(String ingredient:ingredients)
		System.out.println(ingredient);
	System.out.println("The chocolate price is "+price);
	System.out.println("The brandName is "+brandName);
	System.out.println("The chocolate quantity is "+quantityIngrm);
	
	}
}