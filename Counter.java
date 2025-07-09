class Counter{
	public static void issueTicket(String movieName, int noOfTickets, String showTime){
	System.out.println("Counter issuing ticket movieName is " + movieName);

	System.out.println("Counter issued no of Tickets " + noOfTickets);
		Manager.verify(movieName, noOfTickets,showTime);
	}
}