class GiTag {
	GiTag(){
		System.out.println("The GiTag Constructor is invoked");
	}
	GiTag(int tagId,String productName,String state,String category, int yearOfRegistration,String authorizedBody){
		System.out.println("The GiTag Constructor is invoked");
		this.tagId = tagId;
		this.productName = productName;
		this.state = state;
		this.category = category;
		this.yearOfRegistration = yearOfRegistration;
		this.authorizedBody = authorizedBody;
	}
    int tagId;
    String productName;
    String state;
    String category;
    int yearOfRegistration;
    String authorizedBody;
	
	public void getGiTag(){
		
		System.out.println("The GI tag ID is " +tagId);
		System.out.println("The product name is " +productName);
		System.out.println("The state is " +state);
		System.out.println("The category is " +category);
		System.out.println("The year of registration is " +yearOfRegistration);
		System.out.println("The authorized body is " +authorizedBody);
	}
}