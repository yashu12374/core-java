class Speaker{
		static boolean isConnected ;
		static int currentVolume;
	 static int maxVolume = 7;
	 static int minVolume = 1;
	 //onOrOff// increseVolume
	 // decreaseVolume
	 
	 public static void onOrOff(){
	 if(isConnected == false){
			isConnected = true;
			System.out.println("The Speaker is turn on");	
	 } else if(isConnected == true)
	 {
	  isConnected = false;
	  System.out.println("The Speaker is turn off");
	 }
	 
	 }
	// increseVolume
	public static void increseVolume(){
		System.out.println("increseVolume started");
		if(isConnected == true){
			
			if(currentVolume <= maxVolume){
				currentVolume = currentVolume+1;
				System.out.println("The currentVolume is "+currentVolume);
			}else{
				System.out.println("Max Volume Reached");
			}
	}else{
		System.out.println("on madu");
	}
	System.out.println("increseVolume ended");
		}
	// decreaseVolume
	public static void decreaseVolume(){
		System.out.println("decreaseVolume started");
		if(isConnected == true){
			if(currentVolume >= minVolume ){
				currentVolume = currentVolume-1;
				System.out.println("The currentVolume is "+currentVolume);
			}else{
				System.out.println("Min Volume Reached");
			}
		}else{
			System.out.println("Turn on");
		}
		System.out.println("currentVolume ended");
	}

	}
		

