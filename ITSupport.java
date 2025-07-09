class ITSupport{
	public static void verify(String employeeName, String laptopModel, String purpose){
	System.out.println("ITSupport{ verifying request");
	AssetTeam.checkStock(employeeName,laptopModel,purpose);
	
	}
 
 }