class UberEats{
public static double getOrder(String foodName){
		double price =0.0;
		if(foodName == "Masala Banana Chips"){
			price =133.10;
		}
		else if(foodName == "Jowar Chiwda"){
			price =133.93;
		}
		else if(foodName == "Ghoriba"){
			price =144.93;
		}
		else if(foodName == "Jaggery Kaju kalti"){
			price =365;
		}
		else if(foodName == "Chole with rice"){
			price =195;
		}
		else if(foodName == "Dahi puri"){
			price =135.93;
		}
		else if(foodName == "Pappdi chaat"){
			price =135;
		}
		else if(foodName == "Raj Kachori"){
			price =135;
		}
		else if(foodName == "Plain Dhokla"){
			price =49;
		}
		else if(foodName == "Veg Palav"){
			price =135;
		}
		else if(foodName == "Mango Paneer"){
			price =277;
		}
		else if(foodName == "Aamras Poori"){
			price =327;
		}
		else if(foodName == "Samosa Atta kulcha dabeli"){
			price =204;
		}
		else if(foodName == "Veg Biriyani"){
			price =125;
		}
		else if(foodName == "Roti"){
			price =20;
		}
		else if(foodName == "Paneer Butter Masala"){
			price =125;
		}
		else if(foodName == "Chicken Burger"){
			price =120;
		}
		else if(foodName == "French Fries"){
			price =70;
		}
		else if(foodName == "Veg Noodles"){
			price =90;
		}
		else if(foodName == "Gajar Halwa"){
			price =99;
		}
		else if(foodName == "Apple Shake"){
			price =80;
		}
		else if(foodName == "Chicken Popcorn"){
			price =129;
		}
		else if(foodName == "Panner Biriyani"){
			price =370;
		}
		else if(foodName == "Raj Kachori"){
			price =135;
		}
		else if(foodName == "Aloo Tikki Burger"){
			price =49;
		}
		else if(foodName == "Chicken Roll"){
			price =154;
		}
		else if(foodName == "Panner Roll"){
			price =129;
		}
		else if(foodName == "Egg Roll"){
			price =70;
		}
		else if(foodName == "Chicken Burger"){
			price =79;
		}
		else if(foodName == "Masla Grilled Burger"){
			price =105;
		}
		else System.out.println(foodName+ "foodNameis not found");
		
		return price;

}
}
