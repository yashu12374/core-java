class Customers{
	public static void buyTicket(String movieName, int noOfTickets, String showTime){
	System.out.println("Customers buy the tickets");
	Theater.book(movieName,noOfTickets,showTime);
	
	}
}