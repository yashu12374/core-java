class NewsPaperRunner{
	public static void main(String paper[]){
		System.out.println("main started");
		
		//className refernceVariable = new constructor
		NewsPaper newsPaper = new NewsPaper(1, 12, "English","20-07-2025","Tuesday","The Times of India");
		
		newsPaper.getNewspaperInfo();
		
		NewsPaper newsPaper1 = new NewsPaper(2,15, "Kannada","25-07-2025","Friday","Vijayavani");
		newsPaper1.getNewspaperInfo();
		
		/*NewsPaper newsPaper1 = new NewsPaper(); 
		newsPaper1.newsPaperId = 2;
		NewsPaper newsPaper2 = new NewsPaper();
		newsPaper2.newsPaperId = 3;
		NewsPaper newsPaper3 = new NewsPaper();
		newsPaper3.newsPaperId = 4;*/
		
		System.out.println("main ended");
	}
}