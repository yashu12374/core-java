class PMORunner {

	public static void main(String details[]){
	
	System.out.println("main started");
	CabinetMinister cabinetminister = new CabinetMinister("President","PM or Resign");
	PrimeMinister primeminister = new PrimeMinister("Head of the Union Council of Ministers","Decision Making","President",cabinetminister );

	PMO pmo=new PMO("Assists the PM","New Delhi","Prime Minister",primeminister);

	primeminister.getPrimeMinisterInfo();

	System.out.println("main ended");
}
}