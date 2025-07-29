class NetworkRunner{
	public static void main(String type[]){
	System.out.println("main started");
	
	Network network1 = new Network(1,"Airtel","5G",3.5,"Nationwide",250);
    /*network1.networkId = 1;
    network1.providerName = "Airtel";
    network1.type = "5G";
    network1.frequency = 3.5;
    network1.coverage = "Nationwide";
    network1.speed = 250;*/
	
	network1.getNetworkInfo();
	
	Network network2 = new Network(2,"Jio","4G",2.3,"Urban",150);
    /*network2.networkId = 2;
	network2.providerName = "Jio";
	network2.type = "4G";
	network2.frequency = 2.3;
	network2.coverage = "Urban";
	network2.speed = 150;*/
	
	network2.getNetworkInfo();

	Network network3 = new Network(3,"Vi","3G",2.1,"Rural",30);
	/*network3.networkId = 3;
	network3.providerName = "Vi";
	network3.type = "3G";
	network3.frequency = 2.1;
	network3.coverage = "Rural";
	network3.speed = 30;*/
	
	network3.getNetworkInfo();

	Network network4 = new Network(4,"BSNL","4G",2.5,"Nationwide",50);
	/*network4.networkId = 4;
	network4.providerName = "BSNL";
	network4.type = "4G";
	network4.frequency = 2.5;
	network4.coverage = "Nationwide";
	network4.speed = 50;*/
	
	network4.getNetworkInfo();

	Network network5 = new Network(5,"ACT","Wi-Fi",5.0,"Urban",300);
	/*network5.networkId = 5;
	network5.providerName = "ACT";
	network5.type = "Wi-Fi";
	network5.frequency = 5.0;
	network5.coverage = "Urban";
	network5.speed = 300;*/
	
	network5.getNetworkInfo();

	Network network6 = new Network(6,"Hathway","Wi-Fi",2.4,"Urban",180);
	/*network6.networkId = 6;
	network6.providerName = "Hathway";
	network6.type = "Wi-Fi";
	network6.frequency = 2.4;
	network6.coverage = "Urban";
	network6.speed = 180;*/
	
	network6.getNetworkInfo();

    Network network7 = new Network(7,"Excitel","Wi-Fi",5.0,"Urban",275);
	/*network7.networkId = 7;
	network7.providerName = "Excitel";
	network7.type = "Wi-Fi";
	network7.frequency = 5.0;
	network7.coverage = "Urban";
	network7.speed = 275;*/
	
	network7.getNetworkInfo();

	Network network8 = new Network(8,"JioFiber","Wi-Fi",5.0,"Nationwide",500);
	/*network8.networkId = 8;
	network8.providerName = "JioFiber";
	network8.type = "Wi-Fi";
	network8.frequency = 5.0;
	network8.coverage = "Nationwide";
	network8.speed = 500;*/
	
	network8.getNetworkInfo();

    Network network9 = new Network(9,"Tata Comm","5G",3.6,"Urban",220);
	/*network9.networkId = 9;
	network9.providerName = "Tata Comm";
	network9.type = "5G";
	network9.frequency = 3.6;
	network9.coverage = "Urban";
	network9.speed = 220;*/
	
	network9.getNetworkInfo();

    Network network10 = new Network(10,"Idea","3G",2.1,"Rural",25);
	/*network10.networkId = 10;
	network10.providerName = "Idea";
	network10.type = "3G";
	network10.frequency = 2.1;
	network10.coverage = "Rural";
	network10.speed = 25;*/
	
	network10.getNetworkInfo();


    Network network11 = new Network(11,"AT&T","5G",3.4,"Global",280);
	/*network11.networkId = 11;
	network11.providerName = "AT&T";
	network11.type = "5G";
	network11.frequency = 3.4;
	network11.coverage = "Global";
	network11.speed = 280;*/
	
	network11.getNetworkInfo();

	Network network12 = new Network(12,"T-Mobile","4G",2.6,"Urban"130);
	/*network12.networkId = 12;
	network12.providerName = "T-Mobile";
	network12.type = "4G";
	network12.frequency = 2.6;
	network12.coverage = "Urban";
	network12.speed = 130;*/
	
	network12.getNetworkInfo();

    Network network13 = new Network(13,"Verizon","5G",3.7,"Urban",330);
	/*network13.networkId = 13;
	network13.providerName = "Verizon";
	network13.type = "5G";
	network13.frequency = 3.7;
	network13.coverage = "Urban";
	network13.speed = 330;*/
	
	network13.getNetworkInfo();

    Network network14 = new Network(14,"RailWire","Wi-Fi",2.4,"Rural",90);
	/*network14.networkId = 14;
	network14.providerName = "RailWire";
	network14.type = "Wi-Fi";
	network14.frequency = 2.4;
	network14.coverage = "Rural";
	network14.speed = 90;*/
	
	network14.getNetworkInfo();

    Network network15 = new Network(15,"BSNL WiMax","Wi-Fi",2.5,"Rural",85);
    /*network15.networkId = 15;
    network15.providerName = "BSNL WiMax";
    network15.type = "Wi-Fi";
    network15.frequency = 2.5;
    network15.coverage = "Rural";
	network15.speed = 85;*/
	
	network15.getNetworkInfo();

	Network network16 = new Network(16,"SPECTRUM","4G",2.3,"Urban",100);
    /*network16.networkId = 16;
	network16.providerName = "SPECTRUM";
    network16.type = "4G";
    network16.frequency = 2.3;
    network16.coverage = "Urban";
    network16.speed = 100;*/
	
	network16.getNetworkInfo();
	
    Network network17 = new Network(17,"BSNL Fiber","Wi-Fi",5.0,"Nationwide",310);
    /*network17.networkId = 17;
    network17.providerName = "BSNL Fiber";
    network17.type = "Wi-Fi";
    network17.frequency = 5.0;
	network17.coverage = "Nationwide";
    network17.speed = 310;*/
	
	network17.getNetworkInfo();

    Network network18 = new Network(18,"Google Fi","5G",3.5,"Global",270);
    /*network18.networkId = 18;
    network18.providerName = "Google Fi";
    network18.type = "5G";
	network18.frequency = 3.5;
	network18.coverage = "Global";
	network18.speed = 270;*/
	
	network18.getNetworkInfo();

    Network network19 = new Network(19,"Telenor","4G",2.5,"Urban",105);
	/*network19.networkId = 19;
    network19.providerName = "Telenor";
	network19.type = "4G";
	network19.frequency = 2.5;
	network19.coverage = "Urban";
	network19.speed = 105;*/
	
	network19.getNetworkInfo();

    Network network20 = new Network(20,"Orange","5G",3.8,"Europe",320);
    /*network20.networkId = 20;
	network20.providerName = "Orange";
	network20.type = "5G";
	network20.frequency = 3.8;
	network20.coverage = "Europe";
	network20.speed = 320;*/
	
	network20.getNetworkInfo();
	
	
	System.out.println("main ended");
	}
}