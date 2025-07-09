class MoviesRunner{
	public static void main(String[] details){
	System.out.println("main started");
	
	String movieName = "Madeva";
	int noOfTickes = 5;
	String showTime = "2:30 PM";
	
	Customers.buyTicket(movieName,noOfTickes,showTime);
	System.out.println("main ended");
	}
}