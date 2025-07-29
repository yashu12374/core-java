class Roti{
	Roti(){
		System.out.println("The Roti Constructor is invoked");
	}
	Roti(int rotiId,String rotiType,String rotiShape,double price,String size,String preparationTime){
		System.out.println("The Roti Constructor is invoked");
		this.rotiId = rotiId;
		this.rotiType = rotiType;
		this.rotiShape = rotiShape;
		this.price = price;
		this.size = size;
		this.preparationTime = preparationTime;
	}
	int rotiId;
	String rotiType;
	String rotiShape;
	double price;
	String size;
	String preparationTime;
	
	public void getRotiInfo(){
		
		System.out.println("Roti Id: "+rotiId);
		System.out.println("Roti Type: "+rotiType);
		System.out.println("Roti Shape: "+rotiShape);
		System.out.println("Roti price: "+price);
		System.out.println("Roti size: "+size);
		System.out.println("Roti preparationTime: "+preparationTime);
	}
	
	
}