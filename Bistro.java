class Bistro{
public static double getBistroOrder(String foodName){
		double price =0.0;
		if(foodName == "Red Velvet Jar Cake"){
			price =209;
		}
		else if(foodName == "Green Wave Veggie Pizza"){
			price =160;
		}
		else if(foodName == "Gobi Manchurian"){
			price =159;
		}
		else if(foodName == "Masala French Fries"){
			price =70;
		}
		else if(foodName == "Chilli Garlic Potato Shot "){
			price =80;
		}
		else if(foodName == "Paneer Pakoda"){
			price =179;
		}
		else if(foodName == "Samosa"){
			price =20;
		}
		else if(foodName == "Aloo Tikki"){
			price =69;
		}
		else if(foodName == "Margherita Veggie Pizza"){
			price =100;
		}
		else if(foodName == "Walnut Brownie"){
			price =139;
		}
		else if(foodName == "Buns"){
			price =40;
		}
		else if(foodName == "Puri Saagu"){
			price =81;
		}
		else if(foodName == "Set Dosa"){
			price =75;
		}
		else if(foodName == "Vada"){
			price =33;
		}
		else if(foodName == "Idly"){
			price =39;
		}
		else if(foodName == "Spicy Veggie Pizza"){
			price =120;
		}
		else if(foodName == "Chocolate Truffle Jar"){
			price =209;
		}
		else if(foodName == "Roti Sabzi"){
			price =140;
		}
		else if(foodName == "Veg Mini Thali"){
			price =199;
		}
		else if(foodName == "Veg Biryani"){
			price =305;
		}
		else if(foodName == "Paneer Biryani"){
			price =335;
		}
		else if(foodName == "Palak Paneer Rice"){
			price =239;
		}
		else if(foodName == "Rajma Chawal"){
			price =199;
		}
		else if(foodName == "Paneer Lababdar Rice"){
			price =279;
		}
		else if(foodName == "Paneer Tikka Masala Rice"){
			price =279;
		}
		else if(foodName == "Dal Makhani and Rice"){
			price =199;
		}
		else if(foodName == "Paneer Makhani with Flavorful Rice"){
			price =299;
		}
		else if(foodName == "Masala Dosa"){
			price =65;
		}
		else if(foodName == "Mix Fruit Bowl"){
			price =229;
		}
		else if(foodName == "Oreo Shake"){
			price =199;
		}
		else System.out.println(foodName+ "foodName is not found");
		
		return price;
}		
}