class Tv{
static boolean isConnected ;
	static int currentVolume;
	static int maxVolume = 9;
	static int minVolume = 1;
	
	public static void onOrOff(){
	 if(isConnected == false){
			isConnected = true;
			System.out.println("The Tv is turn on");	
	 } else if(isConnected == true)
	 {
	  isConnected = false;
	  System.out.println("The Tv is turn off");
	 }
	 
	 }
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
		System.out.println("Tv is on ");
	}
	System.out.println("increseVolume ended");
		}
		public static void decreseVolume(){
		System.out.println("decreseVolume started");
		if(isConnected == true){
			if(currentVolume >= minVolume ){
				currentVolume = currentVolume-1;
				System.out.println("The currentVolume is "+currentVolume);
			}else{
				System.out.println("Min Volume Reached");
			}
		}else{
			System.out.println("Tv is off");
		}
		System.out.println("decreseVolume ended");
	}

}
