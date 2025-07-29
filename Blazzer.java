class Blazzer{
	
	Blazzer(){
		System.out.println("The Blazzer Constructor is invoked");
	}
	Blazzer(int blazzerId,String brand,String color,String material,String size,double price){
		System.out.println("The Blazzer Constructor is invoked");
		this.blazzerId = blazzerId;
		this.brand = brand;
		this.color = color;
		this.material = material;
		this.size = size;
		this. price = price;
	}
	int blazzerId;
	String brand;
    String color;
    String material;
    String size;
    double price;
	
	public void getBlazzerInfo(){
		
	System.out.println("The blazzer id is "+blazzerId);
	System.out.println("The blazzer brand is "+brand);
	System.out.println("The blazzer color is "+color);
	System.out.println("The blazzer material is "+material);
	System.out.println("The blazzer size is "+size);
	System.out.println("The blazzer price is "+price);
}
}