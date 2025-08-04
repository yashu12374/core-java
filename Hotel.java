class Hotel{

	String hotelName;
	String owerName;
	int noOfWorkers;
	//Floor floor;

	Floor floor new = Floor();
	
	Hotel(){
		
	}
	Hotel(String hotelName,String owerName,int noOfWorkers,Floor floor){
	System.out.println();
	this.hotelName = hotelName;
	this.owerName = owerName;
	this.noOfWorkers = noOfWorkers;
	this.floor = floor;
	}
	
	public void getHotelInfo(){
		System.out.println("Hotel name: "+hotelName);
		System.out.println("Hotel ower name: "+owerName);
		System.out.println("No of workers in hotel: "+noOfWorkers);
		System.out.println(" floor are: ");
		this.floor.getFloorInfo();
	
	}
}