class Swiggy{
		public static double gettakeOrder(String foodName){
		double price =0.0;
		if(foodName == "Burger"){
			price =78.00;
		}
		else if(foodName == "Pizza"){
				price = 99.99;
		}
		else if(foodName == "Plain Rice Meals"){
				price = 259;
		}
		else if(foodName == "Millet Ghee sambar rice bowl and curd rice combo"){
				price = 279;
		}
		else if(foodName == "Millet Paneer Khichdi"){
				price = 249;
		}
		else if(foodName == "Roti with Kadai Veg Curry"){
				price = 259;
		}
		else if(foodName == "Veg Fried Rice"){
				price = 99;
		}
		else if(foodName == "Spiced Butter Milk"){
				price = 60;
		}	
		else if(foodName == "Ragi Malt"){
				price = 70;
		}
		else if(foodName == "Khara Bhata"){
				price = 100;
		}
		else if(foodName == "Kesari Bhath"){
				price = 95.24;
		}
		else if(foodName == "Bisi Bele Bath"){
				price = 114.29;
		}
		else if(foodName == "Cho chow bath"){
				price = 161.90;
		}
		else if(foodName == "Rave Idli"){
				price = 95.24;
		}
		else if(foodName == "Vade"){
				price = 71.43;
		}
		else if(foodName == "Pongal"){
				price = 104.76;
		}
		else if(foodName == "Tomato Rice"){
				price = 104.76;
		}
		else if(foodName == "Puliyogare"){
				price = 104.76;
		}
		else if(foodName == "Badam Halwa"){
				price = 90.48;
		}
		else if(foodName == "Jamoon"){
				price = 66.67;
		}
		else if(foodName == "Poori"){
				price =114.29;
		}
		else if(foodName == "Bonda Soup"){
				price = 104.76;
		}
		else if(foodName == "Rava Masala Dosa"){
				price = 152.38;
		}
		else if(foodName == "Paneer 65"){
				price = 360;
		}
		else if(foodName == "Golden Baby Corn"){
				price = 330;
		}
		else if(foodName == "Chilly Chicken"){
				price = 360;
		}
		else if(foodName == "Chicken Biryani"){
				price = 350;
		}
		else if(foodName == "Non Veg Thali"){
				price = 314;
		}
		else if(foodName == "Veg Thali"){
				price = 226;
		}
		else if(foodName == "Ghee rice with dal Fry"){
				price = 164;
		}
		else if(foodName == "Finger Fish"){
				price = 390;
		}
		else System.out.println(foodName+ "foodName is not in list");
		
		return price;
		}
}