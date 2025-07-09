class Movies {
	public static void make(String movieTitle, String budget) {
	System.out.println("Movie making is started");
	ProductionManager.manageProduction(movieTitle,budget);
	System.out.println("Movie making is ended");

}
}