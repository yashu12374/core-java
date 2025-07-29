class NewsPaper{
	//Special type of method: name of the constructor:
	NewsPaper(){
		System.out.println("NewsPaper Cons is invoked");
	}
	NewsPaper(int newsPaperId,int noOfPages,String language,String date,String day,String companyName){
		System.out.println("NewsPaper Cons is invoked");
		this.newsPaperId = newsPaperId;
		this.noOfPages = noOfPages;
		this.language = language;
		this.date = date;
		this.day = day;
		this.companyName = companyName;
	}
	
	int newsPaperId;
	int noOfPages;
	String language;
	String date;
	String day;
	String companyName;
	
	public void getNewspaperInfo(){
		
		System.out.println("The news paper Id is "+newsPaperId);
		System.out.println("The noOfPages is "+noOfPages);
		System.out.println("The news paper date is "+date);
		System.out.println("The news paper day is "+day);
		System.out.println("The news paper language is "+language);
		System.out.println("The news paper companyName is "+companyName);
	}
}