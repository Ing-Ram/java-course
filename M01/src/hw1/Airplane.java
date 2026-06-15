package hw1;


public abstract class Airplane implements Comparable<Airplane> {
	
	private String tailNumber;
	private String modelNumber;
	private int numPassengers;
	private double fuelLoad;
	
	private String origin;
	
	private int maxLoad;
	
	//M2 Homework Static
	private static int airplaneCount = 0;
	
	private boolean isLanded = true;
	private double MAXIMUM_TAKE_OFF_WEIGHT;
	
	private double averagePaxWeight = 200;
	private double operatingEmptyWeight = 91000; // Will need to calculate this later
	
	public static int DEFAULT_NUM_PASSENGERS = 0;
	public static double DEFAULT_FUEL_LOAD = 0.0;
	public static String DEFAULT_ORIGIN_STRING = "";
	public static int DEFAULT_MAX_LOAD;
	public static String DEFAULT_MODEL_NUMBER = "XXXX-Enter Model-XXXX";
	
	
	
	public Airplane (String tailNumber, String modelNumber, int numPassengers, double fuelLoad, String origin, int maxLoad) {
		this.tailNumber = tailNumber;
		this.fuelLoad = fuelLoad;
		this.modelNumber = modelNumber;
		this.numPassengers = numPassengers;
		this.origin = origin;
		this.maxLoad = maxLoad;
		Airplane.airplaneCount++;
		 
	}
	


	public Airplane(String tailNumber,String modelNumber,int numPassengers ) {
		this(tailNumber, modelNumber, numPassengers, DEFAULT_FUEL_LOAD, DEFAULT_ORIGIN_STRING,DEFAULT_MAX_LOAD);	
	}
	
	public Airplane(String tailNumber,String modelNumber) {
		this(tailNumber, modelNumber, DEFAULT_NUM_PASSENGERS, DEFAULT_FUEL_LOAD, DEFAULT_ORIGIN_STRING,DEFAULT_MAX_LOAD);	
	}

	public Airplane(String tailNumber) {
		this(tailNumber, DEFAULT_MODEL_NUMBER, DEFAULT_NUM_PASSENGERS, DEFAULT_FUEL_LOAD, DEFAULT_ORIGIN_STRING,DEFAULT_MAX_LOAD);	
	}


	public enum Plane_Type {
		PASSENGER, CARGO, PRIVATE;

	}

	public String getTailNumber() {
		return tailNumber;
	}


	public void setTailNumber(String tailNumber) {
		this.tailNumber = tailNumber;
	}

	
	public String getModelNumber() {
		return modelNumber;
	}


	public void setModelNumber(String modelNumber) {
		this.modelNumber = modelNumber;
	}


	public int getNumPassengers() {
		return numPassengers;
	}


	public void setNumPassengers(int numPassengers) {
		this.numPassengers = numPassengers;
	}


	public double getFuelLoad() {
		return fuelLoad;
	}


	public void setFuelLoad(double fuelLoad) {
		this.fuelLoad = fuelLoad;
	}


	public String getOrigin() {
		return origin;
	}


	public void setOrigin(String origin) {
		this.origin = origin;
	}


	public int getMaxLoad() {
		return maxLoad;
	}


	public void setMaxLoad(int maxLoad) {
		this.maxLoad = maxLoad;
	}
	
	
	// M02 Equals Method for sort method
	@Override
	public boolean equals(Object obj) {
		return ( obj instanceof Airplane otherAirplane
				&& this.tailNumber.equals(otherAirplane.tailNumber)
				&& this.modelNumber.equals(otherAirplane.modelNumber)
				);
		
	}
	
	@Override
	public String toString() {
		return "Airplane --> tailNumber=" + tailNumber + ", modelNumber=" + modelNumber + ", numPassengers="
				+ numPassengers + ", fuelLoad=" + fuelLoad + ", origin=" + origin + ", maxLoad=" + maxLoad + ".";
	}
	
	
	// Comparing planes based on the Airplane's origin
	@Override
	public int compareTo(Airplane airplane) {
		return origin.compareTo(airplane.origin);
		
	}

	public void showNumPassengers() {
		System.out.println("There are " + getNumPassengers() + " abord this Passenger plane");
	}


	public double calculateEmptyOperatingWeight(){
		// Example: A Boeing 737-800 scenario
     /*  
            91300,  // OEW 
            160,    // Passengers
            190,    // Avg weight per pax
            5000,   // Cargo
            30000,  // Fuel
            174200, // Structural MTOW (Manufacturer limit)
            160000  // Performance Limit (Short runway today)
           
		*/
		return operatingEmptyWeight;
	}
	
	
	public boolean safeToTakeOff() {
		// TODO Auto-generated method stub
		double totalPassengerWeight = ((double)getNumPassengers() * averagePaxWeight);
		double currentPayLoad = (totalPassengerWeight + getMaxLoad());
		
		double currentTakeOffWeight = calculateEmptyOperatingWeight() + currentPayLoad + getFuelLoad();
		
		MAXIMUM_TAKE_OFF_WEIGHT = 174200; // Manufacturer's recommended weight
		
		System.out.println("--- Weight & Balance Report ---");
        System.out.printf("Operating Empty Weight:  %,10.0f lbs%n", operatingEmptyWeight);
        System.out.printf("Payload (Pax + Cargo):   %,10.0f lbs%n", currentPayLoad);
        System.out.printf("Fuel:                    %,10.0f lbs%n", getFuelLoad());
        System.out.println("-----------------------------------");
        System.out.printf("CURRENT TAKEOFF WEIGHT:  %,10.0f lbs%n", currentTakeOffWeight);
        System.out.printf("LIMIT (Max Weight):%,10.0f lbs%n", MAXIMUM_TAKE_OFF_WEIGHT);
        
        if (currentTakeOffWeight <= MAXIMUM_TAKE_OFF_WEIGHT) {
            System.out.println("STATUS: [SAFE] - You are clear for takeoff.");
            return true;
        } else {
            double excessWeight = currentTakeOffWeight - MAXIMUM_TAKE_OFF_WEIGHT;
            System.out.printf("STATUS: [UNSAFE] - Overweight by %,.0f lbs!%n", excessWeight);
            System.out.println("");
            return false;
        }
	}
	
	public void takeOff() {
		setLanded(false);
		System.out.println("Take off completed");
	}


//M02 HW Static Method
	public static int getAirplaneCount() {
		return Airplane.airplaneCount;
	}



	public boolean isLanded() {
		return isLanded;
	}



	public void setLanded(boolean isLanded) {
		this.isLanded = isLanded;
	} 
	
	
	
}
