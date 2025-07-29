class CourtCaseRunner {
    public static void main(String[] type) {
        System.out.println("Main started");

        CourtCase case1 = new CourtCase(1,"State vs John","State","John","High Court of Delhi","Criminal","Open");
        /*case1.caseId = 1;
        case1.caseTitle = "State vs John";
        case1.plaintiff = "State";
        case1.defendant = "John";
        case1.courtName = "High Court of Delhi";
        case1.caseType = "Criminal";
        case1.status = "Open";*/
        
		case1.getCourtCaseInfo();

        CourtCase case2 = new CourtCase(2,"Ram vs Shyam","Ram","Shyam","District Court","Civil","Pending");
        /*case2.caseId = 2;
        case2.caseTitle = "Ram vs Shyam";
        case2.plaintiff = "Ram";
        case2.defendant = "Shyam";
        case2.courtName = "District Court";
        case2.caseType = "Civil";
        case2.status = "Pending";*/
        
		case2.getCourtCaseInfo();
		
        CourtCase case3 = new CourtCase(3,"XYZ Ltd vs ABC Ltd","XYZ Ltd","ABC Ltd","Commercial Court","Corporate","Closed");
        /*case3.caseId = 3;
        case3.caseTitle = "XYZ Ltd vs ABC Ltd";
        case3.plaintiff = "XYZ Ltd";
        case3.defendant = "ABC Ltd";
        case3.courtName = "Commercial Court";
        case3.caseType = "Corporate";
        case3.status = "Closed";*/
        
		case3.getCourtCaseInfo();

        CourtCase case4 = new CourtCase(4,"Amit vs Metro Corp","Amit Kumar","Metro Corp","Consumer Court","Consumer","Open");
        /*case4.caseId = 4;
        case4.caseTitle = "Amit vs Metro Corp";
        case4.plaintiff = "Amit Kumar";
        case4.defendant = "Metro Corp";
        case4.courtName = "Consumer Court";
        case4.caseType = "Consumer";
        case4.status = "Open";*/
        
		case4.getCourtCaseInfo();

        CourtCase case5 = new CourtCase(5,"Rani vs Mohan","Rani","Mohan","Family Court","Family","Closed");
        /*case5.caseId = 5;
        case5.caseTitle = "Rani vs Mohan";
        case5.plaintiff = "Rani";
        case5.defendant = "Mohan";
        case5.courtName = "Family Court";
        case5.caseType = "Family";
        case5.status = "Closed";*/
        
		case5.getCourtCaseInfo();
        
		CourtCase case6 = new CourtCase(6,"Govt vs Illegal Builders","Government","Builder Group","Supreme Court","Constitutional","Open");
        /*case6.caseId = 6;
        case6.caseTitle = "Govt vs Illegal Builders";
        case6.plaintiff = "Government";
        case6.defendant = "Builder Group";
        case6.courtName = "Supreme Court";
        case6.caseType = "Constitutional";
        case6.status = "Open";*/
        
		case6.getCourtCaseInfo();

        CourtCase case7 = new CourtCase(7,"Arun vs Tax Dept","Arun Sharma","Income Tax Dept","Tribunal Court","Tax","Pending");
        case7.caseId = 7;
        /*case7.caseTitle = "Arun vs Tax Dept";
        case7.plaintiff = "Arun Sharma";
        case7.defendant = "Income Tax Dept";
        case7.courtName = "Tribunal Court";
        case7.caseType = "Tax";
        case7.status = "Pending";*/
        
		case7.getCourtCaseInfo();

        CourtCase case8 = new CourtCase(8,"City Council vs Factory","City Council","Polluting Factory","Environmental Court","Environmental","Open");
        /*case8.caseId = 8;
        case8.caseTitle = "City Council vs Factory";
        case8.plaintiff = "City Council";
        case8.defendant = "Polluting Factory";
        case8.courtName = "Environmental Court";
        case8.caseType = "Environmental";
        case8.status = "Open";*/
        
		case8.getCourtCaseInfo();

        CourtCase case9 = new CourtCase(9,"Tenant vs Landlord","Tenant","Landlord","Rental Court","Property","Closed");
        /*case9.caseId = 9;
        case9.caseTitle = "Tenant vs Landlord";
        case9.plaintiff = "Tenant";
        case9.defendant = "Landlord";
        case9.courtName = "Rental Court";
        case9.caseType = "Property";
        case9.status = "Closed";*/
        
		case9.getCourtCaseInfo();

        CourtCase case10 = new CourtCase(10,"Mahesh vs Builder Corp","Mahesh Babu","Builder Corp","Civil Court","Real Estate","Pending");
        /*case10.caseId = 10;
        case10.caseTitle = "Mahesh vs Builder Corp";
        case10.plaintiff = "Mahesh Babu";
        case10.defendant = "Builder Corp";
        case10.courtName = "Civil Court";
        case10.caseType = "Real Estate";
        case10.status = "Pending";*/
        
		case10.getCourtCaseInfo();
		
		CourtCase case11 = new CourtCase(11,"Neha vs Insurance Co","Neha Singh","SecureLife Insurance","Consumer Court","Insurance","Pending");
        /*case11.caseId = 11;
        case11.caseTitle = "Neha vs Insurance Co";
        case11.plaintiff = "Neha Singh";
        case11.defendant = "SecureLife Insurance";
        case11.courtName = "Consumer Court";
        case11.caseType = "Insurance";
        case11.status = "Pending";*/
        
		case11.getCourtCaseInfo();

        CourtCase case12 = new CourtCase(12,"Priya vs Hospital Trust","Priya Reddy","City Hospital Trust","Health Tribunal","Medical Negligence","Open");
        /*case12.caseId = 12;
        case12.caseTitle = "Priya vs Hospital Trust";
        case12.plaintiff = "Priya Reddy";
        case12.defendant = "City Hospital Trust";
        case12.courtName = "Health Tribunal";
        case12.caseType = "Medical Negligence";
        case12.status = "Open";*/
        
		case12.getCourtCaseInfo();

        CourtCase case13 = new CourtCase(13,"Lalit vs HR Dept","Lalit Kumar","HR Department","Labor Court","Employment","Closed");
        /*case13.caseId = 13;
        case13.caseTitle = "Lalit vs HR Dept";
        case13.plaintiff = "Lalit Kumar";
        case13.defendant = "HR Department";
        case13.courtName = "Labor Court";
        case13.caseType = "Employment";
        case13.status = "Closed";*/
        
		case13.getCourtCaseInfo();

        CourtCase case14 = new CourtCase(14,"Students vs University","Student Union","XYZ University","Education Tribunal","Education","Open");
        /*case14.caseId = 14;
        case14.caseTitle = "Students vs University";
        case14.plaintiff = "Student Union";
        case14.defendant = "XYZ University";
        case14.courtName = "Education Tribunal";
        case14.caseType = "Education";
        case14.status = "Open";*/
        
		case14.getCourtCaseInfo();

        CourtCase case15 = new CourtCase(15,"Ravi vs Car Dealer","Ravi Narayan","FastWheels Auto","Consumer Court","Consumer","Closed");
        /*case15.caseId = 15;
        case15.caseTitle = "Ravi vs Car Dealer";
        case15.plaintiff = "Ravi Narayan";
        case15.defendant = "FastWheels Auto";
        case15.courtName = "Consumer Court";
        case15.caseType = "Consumer";
        case15.status = "Closed";*/
        
		case15.getCourtCaseInfo();

        CourtCase case16 = new CourtCase(16,"NGO vs Plastic Co","Green Earth NGO","Plastic Manufacturers Ltd","Environmental Court","Environmental","Pending");
        /*case16.caseId = 16;
        case16.caseTitle = "NGO vs Plastic Co";
        case16.plaintiff = "Green Earth NGO";
        case16.defendant = "Plastic Manufacturers Ltd";
        case16.courtName = "Environmental Court";
        case16.caseType = "Environmental";
        case16.status = "Pending";*/
        
		case16.getCourtCaseInfo();

        CourtCase case17 = new CourtCase(17,"Shweta vs Software Ltd","Shweta Rao","Software Ltd","Cyber Court","IT Dispute","Open");
        /*case17.caseId = 17;
        case17.caseTitle = "Shweta vs Software Ltd";
        case17.plaintiff = "Shweta Rao";
        case17.defendant = "Software Ltd";
        case17.courtName = "Cyber Court";
        case17.caseType = "IT Dispute";
        case17.status = "Open";*/
        
		case17.getCourtCaseInfo();

        CourtCase case18 = new CourtCase(18,"Local Authority vs Builders","Local Authority","Builders Group","Construction Tribunal","Urban Development","Pending");
        /*case18.caseId = 18;
        case18.caseTitle = "Local Authority vs Builders";
        case18.plaintiff = "Local Authority";
        case18.defendant = "Builders Group";
        case18.courtName = "Construction Tribunal";
        case18.caseType = "Urban Development";
        case18.status = "Pending";*/
        
		case18.getCourtCaseInfo();

        CourtCase case19 = new CourtCase(19,"Anil vs College Mgmt","Anil Kapoor","College Management","Education Tribunal","Student Rights","Closed");
        /*case19.caseId = 19;
        case19.caseTitle = "Anil vs College Mgmt";
        case19.plaintiff = "Anil Kapoor";
        case19.defendant = "College Management";
        case19.courtName = "Education Tribunal";
        case19.caseType = "Student Rights";
        case19.status = "Closed";*/
        
		case19.getCourtCaseInfo();
		
		System.out.println("main ended");
	}
}
		
		