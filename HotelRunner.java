class HotelRunner{
	
	public static void main(String[] type){
	
	Room room1 = new Room("300-400 sq ft,",120,"Bed Room",true,"Queen Bed");
	Floor floor = new Floor();
	System.out.println(floor.room);
	Hotel hotel = new Hotel();
	System.out.println(hotel.floor);
	System.out.println(hotel.floor.room);
	//floor.room = room;*/
	
	/*Room room1 = new Room("300-400 sq ft,",120,"Bed Room",true,"Queen Bed");
	Floor floor = new Floor(15,room1);
	Hotel hotel = new Hotel("Kanchana","Kallesh",67,floor);

		hotel.getHotelInfo();*/
	
	//System.out.println(hotel.floor);
	//hotel.floor = floor;
	// has-A-relationship
	//hotel.floor = floor;
	//hotel.getHotelInfo();
	} 
}