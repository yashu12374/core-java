class Employee{
	public static void requestLaptop(String employeeName, String laptopModel, String purpose){
	System.out.println("Employee request a Laptop");
	CompanyManager.reviewRequest(employeeName,laptopModel,purpose);
	}
}