class Doctor{
	public static void treatment(String patientName,int age, long phoneNumber, String email,String diseaes){
	System.out.println("treatment started");
	Nurse.assist(patientName, age, phoneNumber , email, diseaes);
	System.out.println("treatment ended");
	}
}