class AssetTeam{
	public static void checkStock(String employeeName, String laptopModel, String purpose){
	System.out.println("Asset Team checking stock for laptop");
	Vendor.deliverLaptop(employeeName,laptopModel,purpose);
	
	}
}