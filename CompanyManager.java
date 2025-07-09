class CompanyManager{
	public static void reviewRequest(String employeeName, String laptopModel, String purpose){
	System.out.println("Manager reviewing the request");
	ITSupport.verify(employeeName,laptopModel,purpose);
	}
}