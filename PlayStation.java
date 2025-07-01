class PlayStation {
	static String god = "God of War";
	static String man = "Spider Man";
	static String last = "The last of us part";
	static String west = "Horizon forbidden west";
	static String uncharted = "Uncharted";
	static String gran = "Gran Turism";
	static String ghost = "Ghost of Tsushima";
	static String ring = "Elden Ring";
	static String fifa = "FiFa 24";
	static String call = "Call of duty";
static String games[] ={god,man,last,west,uncharted,gran,ghost,ring,fifa,call};

public static void main(String[] gameslist){
	String god = "God of War";
	String man = "Spider Man";
	String last = "The last of us part";
	String west = "Horizon forbidden west";
	String uncharted = "Uncharted";
	String gran = "Gran Turism";
	String ghost = "Ghost of Tsushima";
	String ring = "Elden Ring";
	String fifa = "FiFa 24";
	String call = "Call of duty";
	String games[] ={god,man,last,west,uncharted,gran,ghost,ring,fifa,call};
	System.out.println("main started");
	System.out.println("PlayStation games are ");
	//System.out.println("PlayStation games are "+ games.length);
	//System.out.println(games[0] +" "+ games[1] +" "+ games[2] +" "+ games[3] +" "+ games[4] +" "+ games[5] +" "+ games[6] +" "+ games[7] +" "+ games[8] +" "+ games[9]);
	for(String game : games){
		System.out.println(game);
	}
	System.out.println("main ended");
	}
}