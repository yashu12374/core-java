class Editor {
	public static void edit(String movieTitle, String budget) {
	System.out.println("Editing is started");
	Producer.release(movieTitle,budget);
	System.out.println("Editing is ended");
}
}