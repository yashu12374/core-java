class Theater{
	public static void book(String movieName, int noOfTickets,String showTime){
	System.out.println("Theater tickets booking started");
	Counter.issueTicket(movieName,noOfTickets,showTime);
	System.out.println("Theater tickets booking done");
	}
}