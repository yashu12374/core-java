class Blade{
	
	Blade(){
		System.out.println("The Blade Constructor is invoked");
	}
		Blade(int bladeId,String brand,String color,String material,String bladeType,double price){
		System.out.println("The Blade Constructor is invoked");
		this.bladeId = bladeId;
		this.brand = brand;
		this.color = color;
		this.bladeType = bladeType;
		this.price = price;
	}
	
	int bladeId;
    String brand;
    String color;
    String material;
    String bladeType;
    double price;
	
	public void getBladeInfo(){
	
	System.out.println("The blade id is "+bladeId);
	System.out.println("The blade brand is "+brand);
	System.out.println("The blade color is "+color);
	System.out.println("The blade material is "+material);
	System.out.println("The blade Type is "+bladeType);
	System.out.println("The blade price is "+price);
}
}