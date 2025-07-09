class Hospitals{
	public static void checkUp(String patientName, int age, long phoneNumber, String email, String disease){
	System.out.println("started with check up");
	Doctor.treatment(patientName,age, phoneNumber,email, disease );
	System.out.println("check up is done");    
	}
}