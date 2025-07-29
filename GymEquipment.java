class GymEquipment {
	GymEquipment(){
		System.out.println("The GymEquipment Constructor is invoked");
	}
	GymEquipment(int equipmentId,String name,String type,String type,double price,String brand,String material, String countryOfOrigin){
		System.out.println("The GymEquipment Constructor is invoked");
		this.equipmentId = equipmentId;
		this.name = name;
		this.type = type;
		this.price = price;
		this.brand = brand;
		this.material = material;
		this.countryOfOrigin = countryOfOrigin;
	}
    int equipmentId;
    String name;
    String type;
    double price;
    String brand;
    String material;
    String countryOfOrigin;
	
	public void getGymInfo(){
		
		System.out.println("Equipment ID: " +equipmentId);
        System.out.println("Name: " +name);
        System.out.println("Type: " +type);
        System.out.println("Price: " +price);
        System.out.println("Brand: " +brand);
        System.out.println("Material: " +material);
        System.out.println("Country of Origin: " +countryOfOrigin);
	}
}
