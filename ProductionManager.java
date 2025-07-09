class ProductionManager {
	public static void manageProduction(String movieTitle, String budget) {
	System.out.println("Production started");
	Director.direct(movieTitle,budget);
	System.out.println("Production ended");
}
}