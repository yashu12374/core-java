class Floor{
	
	Room room = new Room();
	int floorNo;
	//Room room;
	
	Floor(){
		
	}
	
	Floor(int floorNo,Room room){
		this.floorNo = floorNo;
		this.room = room;
	}
	
	public void getFloorInfo(){
		System.out.println(" floor no is: "+floorNo);
		System.out.println(" room: ");
		this.room.getRoomInfo();
	}
}