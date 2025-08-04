class Room{

	String roomSize;
	int roomNo;
	String type;
	boolean isBalconyAvailable;
	String bedType;
	
	Room(){
		
	}
	
	Room(String roomSize,int roomNo,String type,boolean isBalconyAvailable,String bedType){
		this.roomSize = roomSize;
		this.roomNo = roomNo;
		this.type = type;
		this.isBalconyAvailable = isBalconyAvailable;
		this.bedType = bedType;
		
	}
	
	public void getRoomInfo(){
		System.out.println("roomSize: "+roomSize);
		System.out.println("roomNo: "+roomNo);
		System.out.println("type: "+type);
		System.out.println("isBalconyAvailable: "+isBalconyAvailable);
		System.out.println("bedType: "+bedType);
		
	}
}