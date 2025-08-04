class Invitee {
	
	int inviteeId;
    String name;
    String email;
    String role; 
	
	Invitee(int inviteeId,String name,String email,String role){
	
		this.inviteeId = inviteeId;
		this.name =name;
		this.email = email;
		this.role = role;
	}
	
	public void getInviteeInfo(){
	
		System.out.println("Invitee id: "+inviteeId);
		System.out.println("Invitee name: "+name);
		System.out.println("Invitee email: "+email);
		System.out.println("Invitee role: "+role);
	}
}