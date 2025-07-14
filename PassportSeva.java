class PassportSeva{
	static String passportOffice;
	static String givenName;
	static String surName;
	static String dateOfbrith;
	static String email;
	static String loginId;
	static String passWord;
	static String confirmPassword;
	static String hintQuestion;
	static String hintAnswer;
	static String enterChractersDisplayed;
	
	public static boolean registerUser(String ppOffice,String gName, String sName,String dob,String mail,String loginId,String pwd, String cPwd ,String hQuestion,String hAnswer,String enterCD){
		boolean isUserRegistered = false;
		
		boolean isUserValidate = PassportUserValidator.validatePassportUser(ppOffice,gName,sName,dob,mail,loginId,pwd,cPwd,hQuestion,hAnswer,enterCD);
		
		if(isUserValidate == true)
			isUserRegistered = true;
		else System.out.println("User is not validator and registered success");
		
		
				return isUserRegistered;
	}
			

     public static void getUserInfo(){
		 
		    passportOffice = PassportUserValidator.passportOffice;
			givenName = PassportUserValidator.givenName;
			surName = PassportUserValidator.surName;
			dateOfbrith = PassportUserValidator.dateOfbrith;
			email = PassportUserValidator.email;
			loginId = PassportUserValidator.loginId;
			passWord = PassportUserValidator.passWord;
			confirmPassword = PassportUserValidator.confirmPassword;
			hintQuestion = PassportUserValidator.hintQuestion;
			hintAnswer = PassportUserValidator.hintAnswer;
			enterChractersDisplayed = PassportUserValidator.enterChractersDisplayed;
			
			
		 System.out.println("the passport Office is: "+passportOffice);
		 System.out.println("the given name is: "+givenName);
		 System.out.println("the Sur name is: "+surName);
		 System.out.println("the date of brith is: "+dateOfbrith);
		 System.out.println("the email id is: "+email);
		 System.out.println("the loginId is: "+loginId);
		 System.out.println("the password is: "+passWord);
		 System.out.println("the confirm passWord is same as passWord: "+confirmPassword);
		 System.out.println("the hint question is: "+hintQuestion);
		 System.out.println("the hint answer is: "+hintAnswer);
		 System.out.println("the enter character displayed: "+enterChractersDisplayed);
		
	}

}