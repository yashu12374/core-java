class Meeting{

	int meetingId;
    String subject;
    String date;              
    String startTime;
	Invitee invitee;
	
	Meeting(int meetingId,String subject,String date,String startTime,Invitee invitee){
	
		this.meetingId = meetingId;
		this.subject = subject;
		this.date = date;
		this.startTime = startTime;
		this.invitee = invitee;
	}
	
	public void getMeetingInfo(){
		
		System.out.println("Meeting id: "+meetingId);
		System.out.println("Meeting subject: "+subject);
		System.out.println("Meeting date: "+date);
		System.out.println("Meeting startTime: "+startTime);
		System.out.println("Invitee information: ");
		this.invitee.getInviteeInfo();
	}
}