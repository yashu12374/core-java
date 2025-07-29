class ForestSafari {
    ForestSafari(){
		System.out.println("The ForestSafari Constructor is invoked");
	}
	ForestSafari(int safariId,String location,String safariType,double durationInHours,int maxPeopleAllowed,double ticketPrice){
		System.out.println("The ForestSafari Constructor is invoked");
		this.safariId = safariId;
		this.location = location;
		this.safariType = safariType;
		this.durationInHours = durationInHours;
		this.maxPeopleAllowed = maxPeopleAllowed;
		this.ticketPrice = ticketPrice;
	}
	
	int safariId;
    String location;
    String safariType;
    double durationInHours;
    int maxPeopleAllowed;
    double ticketPrice;
	
	public void getForestSafari(){
		
		System.out.println("Safari ID: " +safariId);
		System.out.println("Location: " +location);
		System.out.println("Safari Type: " +safariType);
		System.out.println("Duration (hrs): " +durationInHours);
		System.out.println("Max People: " +maxPeopleAllowed);
		System.out.println("Ticket Price: " +ticketPrice);
	}
}