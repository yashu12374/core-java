class Apartments {
    static String apartmentName;
    static String location;
    static long pincode;
    static String builderName;
    static int establishedYear;
    static int totalFlats;
    static int totalBlocks;
    static int PerBlock;
    static String facilities;
    static String security;
    static String parking;
    static String maintenanceTeam;
    static String apartmentType;
    static String waterSupply;
    static String website;
	static int numberOfLifts;

    public static void main(String[] details) {
        System.out.println("The Apartment Name is " + apartmentName);
        System.out.println("The Apartment Location is " + location);
        System.out.println("The Apartment Pincode is " + pincode);
        System.out.println("The Builder Name is " + builderName);
        System.out.println("The Apartment was Established in " + establishedYear);
        System.out.println("Total Number of Flats " + totalFlats);
        System.out.println("Total Number of Blocks " + totalBlocks);
        System.out.println("Number of Floors per Block  " + PerBlock);
        System.out.println("Amenities Available " + facilities);
        System.out.println("Security Arrangements " + security);
        System.out.println("Parking Facility " + parking);
        System.out.println("Maintenance Team " + maintenanceTeam);
        System.out.println("Apartment Types Available " + apartmentType);
        System.out.println("Water Supply " + waterSupply);
        System.out.println("Website " + website);
		System.out.println("Number of lifts "+numberOfLifts);
		
		//re-Init
		String apartmentName = "Green Heights Residency";
        String location = "Whitefield Bengaluru";
        long pincode = 560066;
        String builderName = "Skyline Builders Pvt. Ltd.";
        int establishedYear = 2015;
        int totalFlats = 120;
        int totalBlocks = 4;
        int PerBlock = 10;
        String facilities = "Swimming Pool, Gym, Clubhouse, Garden, Children's Play Area";
        String security = "24/7 Security with CCTV";
        String parking = "Covered Parking Available";
        String maintenanceTeam = "Available";
        String apartmentType = "2BHK / 3BHK / 4BHK";
        String waterSupply = "Cauvery Water + Borewell";
        String website = "www.greenheightsresidency.com";
	    int numberOfLifts = 1;
		
		System.out.println("The Apartment Name is " + apartmentName);
        System.out.println("The Apartment Location is " + location);
        System.out.println("The Apartment Pincode is " + pincode);
        System.out.println("The Builder Name is " + builderName);
        System.out.println("The Apartment was Established in " + establishedYear);
        System.out.println("Total Number of Flats " + totalFlats);
        System.out.println("Total Number of Blocks " + totalBlocks);
        System.out.println("Number of Floors per Block  " + PerBlock);
        System.out.println("Amenities Available " + facilities);
        System.out.println("Security Arrangements " + security);
        System.out.println("Parking Facility " + parking);
        System.out.println("Maintenance Team " + maintenanceTeam);
        System.out.println("Apartment Types Available " + apartmentType);
        System.out.println("Water Supply " + waterSupply);
        System.out.println("Website " + website);
		System.out.println("Number of lifts "+numberOfLifts);
    }
}
