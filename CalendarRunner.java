class CalendarRunner{

	public static void main(String details[]){
	
	System.out.println("main started");
	
	Invitee invitee = new Invitee(1,"Thanu","thanu34@gmail.com","manager");
	
	Meeting meeting = new Meeting(12,"Project Review","2025-07-25","10.00am",invitee);
	
	Calendar calender = new Calendar("Work Schedule","ower@company.com","Work",12,meeting);
	calender.getCalenderInfo();
	
	System.out.println("main ended");
	}
}