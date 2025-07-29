class Jacket{

	int jacketId;
	String color;
	String brand;
	char size;
	double price;
	String materialType;
	
	Jacket(){
		
	}
	
	Jacket(int jacketId,String color,String brand,char size,double price,String materialType){
		this.jacketId = jacketId;
		this.color = color;
		this.brand = brand;
		this.size = size;
		this.price = price;
		this.materialType = materialType;
	}
	
	public void getJacketInfo(){
		System.out.println("The jacketId is "+jacketId);
		System.out.println("The jacket color is "+color);
		System.out.println("The jacket brand is "+brand);
		System.out.println("The jacket size is "+size);
		System.out.println("The jacket price is "+price);
		System.out.println("The jacket materialType is "+materialType);
	}
}