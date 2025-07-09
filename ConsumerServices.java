class ConsumerServices{
	public static void reportIssue(String consumerName, int age,long phoneNum){
	System.out.println("Started issue report");
	Executive.handle(consumerName,age,phoneNum);
	System.out.println("endede issue report");
	}
}