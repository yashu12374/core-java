class Vendor{
	public static void deliverLaptop(String employeeName, String laptopModel, String purpose){
	System.out.println("Vendor delivering a Laptop is employee: "+ employeeName);
	System.out.println("Vendor delivering a Laptop model name is: "+laptopModel);
	System.out.println("Vendor delivering a Laptop in company purpose is: "+purpose);
	CompanyRecords.record();
	System.out.println("Vendor delivery done");
	
	}
}