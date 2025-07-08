class Ac{
	static boolean isConnented;
	static int currentTemperature;
	static int maxTemperature = 8;
	static int minTemperature = 1;
	
	public static void onOrOff(){
	if(isConnented == false){
		isConnented = true;
		System.out.println("The Ac is turn on");
	}else if(isConnented == true)
	{
	isConnented = false;
	System.out.println("The Ac is turn off");
	}
	}

	public static void increseTemperature(){
		System.out.println("increseTemperature started");
		if(isConnented == true){
			if(currentTemperature <= maxTemperature){
				currentTemperature = currentTemperature+1;
				System.out.println("The currentTemperature is "+currentTemperature);
			}else{
				System.out.println("Max Temperature reached");
			}
		}else{
			System.out.println("turn on Ac ");
		}
		System.out.println("increseTemperature ended");
	}
	
	public static void decreseTemperature(){
		System.out.println("decreseTemperaturestarted");
		if(isConnented == true){
			if(currentTemperature > minTemperature){
				currentTemperature = currentTemperature-1;
				System.out.println("The currentTemperature is "+currentTemperature);
			}else{
				System.out.println("min Temperature reached");
			}
		}else{
			System.out.println("off Ac");
		}
		System.out.println("decreseTemperature ended");
	}
	}

