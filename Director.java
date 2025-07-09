class Director {
	public static void direct(String movieTitle, String budget) {
	System.out.println("Direction started");
	Cinematographer.shoot(movieTitle,budget);
	System.out.println("Direction started");
}
}