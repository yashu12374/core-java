class ChatShop {
	/*static String one = "Pani puri";
	static String two = "Sev puri";
	static String three = "Bhael puri";
	static String four = "Dahi puri";
	static String five = "Masal puri";
	static String six = "Samosa";
	static String seven = "Corn";
	static String eight = "Gobi";
	static String nine = "Palak gobi";
	static String ten = "Fruit Chaat";
static String chats[] = {one,two,three,four,five,six,seven,eight,nine,ten};*/

public static void main(String[] chatslist){
	String one = "Pani puri";
	String two = "Sev puri";
	String three = "Bhael puri";
	String four = "Dahi puri";
	String five = "Masal puri";
	String six = "Samosa";
	String seven = "Corn";
	String eight = "Gobi";
	String nine = "Palak gobi";
	String ten = "Fruit Chaat";
	String chats[] = {one,two,three,four,five,six,seven,eight,nine,ten};
	System.out.println("main started");
	System.out.println("The chats names are ");
	//System.out.println("The chats names are "+ chats.length);
	//System.out.println(chats[0] +" "+ chats[1] +" "+ chats[2] +" "+ chats[3] +" "+ chats[4] +" "+ chats[5] +" "+ chats[6] +" "+ chats[7] +" "+ chats[8] +" "+ chats[9]);
		for(String chat : chats){
		System.out.println(chat);
	}
	System.out.println("main ended");
}
}