class BusBookingRunner{
	public static void main(String[] details){
	
	boolean isBooking = BusBooking.bookingRegister("Shobha","b",40,"Female",9480102585l,"shobhakallesh12@gmail.com","shivmogga","8:00 pm",350);
	System.out.println("Bus is booking "+isBooking);
	
	BusBooking.getUserInfo();
	}
}