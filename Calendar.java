class Calendar{

	String calendarName;
    String ownerEmail;
    String calendarType;      
    int totalMeetings;
    Meeting meeting;
	
	Calendar(String calendarName,String ownerEmail,String calendarType,int totalMeetings,Meeting meeting){
		
		this.calendarName = calendarName;
		this.ownerEmail = ownerEmail;
		this.calendarType = calendarType;
		this.meeting = meeting;
	}
	
	public void getCalenderInfo(){
	
	System.out.println("Calendar name: "+calendarName);
	System.out.println("Calendar ownerEmail: "+ownerEmail);
	System.out.println("Calendar type: "+calendarType);
	System.out.println("Meeting information: ");
	this.meeting.getMeetingInfo();
	}

}