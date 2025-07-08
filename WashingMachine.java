class WashingMachine{

static boolean isConnected;
	static int currentSpeed;
	static int maxSpeed =5;
	static int minSpeed =0;
	
	public static void onOrOff(){
	if(isConnected == false){
		isConnected = true;
		System.out.println("The washing machine is turn on");
	} else if(isConnected == true)
	{
	 isConnected = false;
	 System.out.println("The washing machine is turn off");
	}
	}
	
	public static void increseSpeed(){
		System.out.println("increseSpeed started");
		if(isConnected == true){
		
			if(currentSpeed <= maxSpeed){
				currentSpeed = currentSpeed+1;
				System.out.println("The Current Speed is "+currentSpeed);
			}else {
				System.out.println("Max Speed reached");
			}
		}else{
			System.out.println("Turn on washing machine");
		}
		System.out.println("increseSpeed ended");
	}
	
	public static void decreseSpeed(){
		System.out.println("decreseSpeed started");
		if(isConnected == true){
			if(currentSpeed > minSpeed){
				currentSpeed = currentSpeed-1;
				System.out.println("The Current Speed is "+currentSpeed);
			}else{
				System.out.println("Min Speed reached");
			}
		}else{
			System.out.println("off washing machine");
		}
		System.out.println("decreseSpeed ended");
	}
	}
	