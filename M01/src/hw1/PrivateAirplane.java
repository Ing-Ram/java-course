package hw1;
public class PrivateAirplane extends Airplane {
	
	private String DEFAULT_OWNER = "Need Owner";
	private boolean massageTable;
	public PrivateAirplane(String tailNumber, String modelNumber, int numPassengers, double fuelLoad, String origin, int maxLoad) {
		super(tailNumber, modelNumber, numPassengers, fuelLoad, origin, maxLoad);
	}
	
	public PrivateAirplane(String tailNumber, String modelNumber, int numPassengers, double fuelLoad, String origin, int maxLoad, String owner) {
		super(tailNumber, modelNumber, numPassengers, fuelLoad, origin, maxLoad);
		this.DEFAULT_OWNER = owner;
	}
	
	public PrivateAirplane(String tailNumber, String modelNumber, int numPassengers, double fuelLoad, String origin, int maxLoad, String owner, boolean massageTable) {
		super(tailNumber, modelNumber, numPassengers, fuelLoad, origin, maxLoad);
		this.DEFAULT_OWNER = owner;
		this.setMassageTable(massageTable);
	}
	
	public PrivateAirplane(String tailNumber, String modelNumber) {
//		super(tailNumber, modelNumber, numPassengers, fuelLoad, origin, maxLoad);	
		this(tailNumber, modelNumber, DEFAULT_NUM_PASSENGERS, DEFAULT_FUEL_LOAD, DEFAULT_ORIGIN_STRING,DEFAULT_MAX_LOAD);	

	}
	
	public void massageTableSetup() {
		if (isMassageTable())
			System.out.println("Massage table is set up in Private Plane");	
		else
			System.out.println("Massage table NOT included");
		
	}
	
	public int numVIP() {
		
		return 4;
	}
	
	
	
	
	@Override
	public String toString() {
		return "Private " + super.toString() + " Owner: " + DEFAULT_OWNER +"\n";
	}
	
	

	public String getDEFAULT_OWNER() {
		return DEFAULT_OWNER;
	}

	public void setDEFAULT_OWNER(String owner) {
		this.DEFAULT_OWNER = owner;
	}
	
	
	@Override
	public boolean equals(Object obj) {
		return ( 
				super.equals(obj)
				&& obj instanceof PrivateAirplane otherAirplane
				&& this.getDEFAULT_OWNER().equals(otherAirplane.getDEFAULT_OWNER())
				);
		
	}

	public boolean isMassageTable() {
		return massageTable;
	}

	public void setMassageTable(boolean massageTable) {
		this.massageTable = massageTable;
	}
}
