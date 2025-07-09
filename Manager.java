class Manager{
	public static void verify(String movieName, int noOfTickets, String showTime){
		System.out.println("manager verifying ticket booking and Show time " + showTime);
		Security.check();
		System.out.println("manager verification done");
	}
}