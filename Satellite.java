class Satellite {
    static String satelliteName;
    static String country;
    static String agency;
    static int launchYear;
    static String launchVehicle;
    static String launchSite;
    static String missionType;
    static int weightKg;
    static String orbitType;
    static String payloads;
    static int missionLifeYears;
    static String currentStatus;
    static String powerSource;
    static String specialFeature;
    static String website;

    public static void main(String[] args) {
        System.out.println("The Satellite Name is " + satelliteName);
        System.out.println("The Satellite Country is " + country);
        System.out.println("The Satellite Agency is " + agency);
        System.out.println("The Satellite Launch Year is " + launchYear);
        System.out.println("The Satellite Launch Vehicle is " + launchVehicle);
        System.out.println("The Satellite Launch Site is " + launchSite);
        System.out.println("The Satellite Mission Type is " + missionType);
        System.out.println("The Satellite Weight is " + weightKg + " kg");
        System.out.println("The Satellite Orbit Type is " + orbitType);
        System.out.println("The Satellite Payloads include " + payloads);
        System.out.println("The Satellite Mission Life is " + missionLifeYears + " years");
        System.out.println("The Satellite Current Status is " + currentStatus);
        System.out.println("The Satellite Power Source is " + powerSource);
        System.out.println("The Satellite Special Feature is " + specialFeature);
        System.out.println("The Satellite Website is " + website);
		
		//re-Init
		
		String satelliteName = "INSAT-3DR";
        String country = "India";
        String agency = "ISRO (Indian Space Research Organisation)";
        int launchYear = 2016;
        String launchVehicle = "GSLV-F05";
        String launchSite = "Satish Dhawan Space Centre, Sriharikota";
        String missionType = "Meteorological and Weather Observation";
        int weightKg = 2211;
        String orbitType = "Geostationary Orbit";
        String payloads = "Imager, Sounder, Data Relay Transponder, Satellite Aided Search and Rescue (SAS&R)";
        int missionLifeYears = 10;
        String currentStatus = "Active";
        String powerSource = "Solar Panels";
        String specialFeature = "Improved Weather Forecasting and Disaster Monitoring";
        String website = "www.isro.gov.in";
		
		System.out.println("The Satellite Name is " + satelliteName);
        System.out.println("The Satellite Country is " + country);
        System.out.println("The Satellite Agency is " + agency);
        System.out.println("The Satellite Launch Year is " + launchYear);
        System.out.println("The Satellite Launch Vehicle is " + launchVehicle);
        System.out.println("The Satellite Launch Site is " + launchSite);
        System.out.println("The Satellite Mission Type is " + missionType);
        System.out.println("The Satellite Weight is " + weightKg + " kg");
        System.out.println("The Satellite Orbit Type is " + orbitType);
        System.out.println("The Satellite Payloads include " + payloads);
        System.out.println("The Satellite Mission Life is " + missionLifeYears + " years");
        System.out.println("The Satellite Current Status is " + currentStatus);
        System.out.println("The Satellite Power Source is " + powerSource);
        System.out.println("The Satellite Special Feature is " + specialFeature);
        System.out.println("The Satellite Website is " + website);
    }
}
