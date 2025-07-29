class Coin{
	Coin(){
		System.out.println("The Coin Constructor is invoked");
	}
	Coin(int coinId,String country,String denomination,String material,int yearOfMinting ,String shape){
		System.out.println("The Coin Constructor is invoked");
		this.coinId = coinId;
		this.country = country;
		this.denomination = denomination;
		this.material = material;
		this.yearOfMinting = yearOfMinting;
		this.shape = shape;
	}
	int coinId;
    String country;
    String denomination;  
    String material;      
    int yearOfMinting;
	String shape;
	
	public void getCoinInfo(){
		
	System.out.println("The coin id is " +coinId);
	System.out.println("The coin country is " +country);
	System.out.println("The coin denomination is " +denomination);
	System.out.println("The coin material is " +material);
	System.out.println("The coin year of minting is " +yearOfMinting);
	System.out.println("The coin shape is " +shape);
	}
}