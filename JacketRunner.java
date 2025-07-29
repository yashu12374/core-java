class JacketRunner{

	public static void main(){
		
	}
	public static void main(String jack[]){
		
		System.out.println("main strted");
		
		Jacket jacket = new Jacket();
		jacket.size = 'M';
		
		jacket.getJacketInfo();
		
		Jacket jacket1 = new Jacket(2,"Black","Namma Brand",'l',850.00,"Leather");
		
		jacket1.getJacketInfo();
		
		System.out.println("main ended");
		
	}
}