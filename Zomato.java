class Zomato{
 public static double getOrder(String foodName){
		double price =0.0;
		if(foodName == "Non Veg Club Sandwich"){
			price =238.10;
		}
		else if(foodName == "Vegetable Biryani"){
			price =525;
		}
		else if(foodName == "Chicken Dum Biryani"){
			price =595;
		}
		else if(foodName == "Chocolate Truffle Cake"){
			price =138.10;
		}
		else if(foodName == "Ferrero Rocher Pastry"){
			price =152.10;
		}
		else if(foodName == "Non Veg Club Sandwich"){
			price =238.10;
		}
		else if(foodName == "Special Mysore Paak"){
			price =120;
		}
		else if(foodName == "Motichoor laddu"){
			price =120.10;
		}
		else if(foodName == "Butter Garlic Prawn"){
			price =376.20;
		}
		else if(foodName == "Scrambles Egg"){
			price =123.80;
		}
		else if(foodName == "Greek Salad"){
			price =190.48;
		}
		else if(foodName == "Mango Royale Shake"){
			price =219.05;
		}
		else if(foodName == "Cocoa Carmel"){
			price =152.80;
		}
		else if(foodName == "Classic Chicken Roll"){
			price =479;
		}
		else if(foodName == "Besan Laddu"){
			price =190;
		}
		else if(foodName == "Soan Papdi"){
			price =190;
		}
		else if(foodName == "Chum chum"){
			price =123.80;
		}
		else if(foodName == "Kaju katli"){
			price =340;
		}
		else if(foodName == "Kesar jalebi"){
			price =175;
		}
		else if(foodName == "Brocolli chips"){
			price =133.80;
		}
		else if(foodName == "Mamoul"){
			price =171.43;
		}
		else if(foodName == "Rasgulla"){
			price =45;
		}
		else if(foodName == "Pav Bhaji"){
			price =175;
		}
		else if(foodName == "Rajma with rice"){
			price =195;
		}
		else if(foodName == "Paneer Bread Pakoda"){
			price =65;
		}
		else if(foodName == "Samosa"){
			price =45;
		}
		else if(foodName == "Farmhouse pizza"){
			price =269;
		}
		else if(foodName == "Fruit Zest Sudae"){
			price =209;
		}
		else if(foodName == "Dry Fruit Special"){
			price =209;
		}
		else if(foodName == "Biscoff Shot"){
			price =209;
		}
		else System.out.println(foodName + "foodName is not found");
		
		return price;
}
}