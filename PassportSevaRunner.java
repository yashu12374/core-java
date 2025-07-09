class PassportSevaRunner{
	public static void main(String[] seva){
	
	boolean userIsRegistered = PassportSeva.registerUser("BaBa", "Das");
	System.out.println("Is user registered "+ userIsRegistered);
	
	PassportSeva.getUserInfo();
	}

}