class PlayStore {
	/*static String whatsApp = "whatsApp Messenger";
	static String you = "You Tube";
	static String insta = "Instagram";
	static String map = "Google maps";
	static String book = "FaceBook";
	static String chat = "Snapchat";
	static String spotify = "Spotify";
	static String zoom = "Zoom";
	static String pay = "Google pay";
	static String phone = "Phone Pay";
static String appNames[] = {whatsApp,you,insta,map,book,chat,spotify,zoom,pay,phone};*/

public static void main(String[] app){
	String whatsApp = "whatsApp Messenger";
	String you = "You Tube";
	String insta = "Instagram";
	String map = "Google maps";
	String book = "FaceBook";
	String chat = "Snapchat";
	String spotify = "Spotify";
	String zoom = "Zoom";
	String pay = "Google pay";
	String phone = "Phone Pay";
	String appNames[] = {whatsApp,you,insta,map,book,chat,spotify,zoom,pay,phone};
	System.out.println("main started");
	System.out.println("playStore Apps are ");
	//System.out.println("playStore Apps are "+ appNames.length);
	//System.out.println(appNames[0] +" "+ appNames[1] +" "+ appNames[2] +" "+ appNames[3] +" "+ appNames[4] +" "+ appNames[5] +" "+ appNames[6] +" "+ appNames[7] +" "+ appNames[8] +" "+ appNames[9]);
	for(String appName : appNames){
		System.out.println(appName);
	}
	System.out.println("main ended");
	}

}

