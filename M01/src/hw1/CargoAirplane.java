package hw1;
public class CargoAirplane extends Airplane {
	// M3 HOMEWORK ENUM
	public enum CargoType {
		GENERAL,
		HAZARDOUS,
		PERISHABLE,
		LIVESTOCK;

		public String getCargoType(CargoType type){
			return type.toString();
		}

		

		

	}
	
	
	public CargoType type;
	
	
	public CargoAirplane(String tailNumber, String modelNumber, int numPassengers, double fuelLoad, String origin, int maxLoad) {
		super(tailNumber, modelNumber, numPassengers, fuelLoad, origin, maxLoad);	

	}
	
	public CargoAirplane(String tailNumber, String modelNumber) {
//		super(tailNumber, modelNumber, numPassengers, fuelLoad, origin, maxLoad);	
		this(tailNumber, modelNumber, DEFAULT_NUM_PASSENGERS, DEFAULT_FUEL_LOAD, DEFAULT_ORIGIN_STRING,DEFAULT_MAX_LOAD);	

	}
	
	// M3 HOMEWORK ENUM
	public CargoAirplane(String tailNumber, String modelNumber, CargoType type) {
//		super(tailNumber, modelNumber, numPassengers, fuelLoad, origin, maxLoad);	
		this(tailNumber, modelNumber, DEFAULT_NUM_PASSENGERS, DEFAULT_FUEL_LOAD, DEFAULT_ORIGIN_STRING,DEFAULT_MAX_LOAD);	
		this.type = type;
	}
	
	
	@Override
	public String toString() {
		return "Cargo " + super.toString() + " Type of Cargo: " + type + "\n";
	}
	
	public double displayNumOfParcelWT(int boxes) {
		double avgWeight = 25.0;
		
		return boxes * avgWeight;
		
	}
	
	@Override
	public void takeOff() {
		System.out.println("Taking off, but need to set logic for isSafeToTakeOff");
		
	}
	
	public void unloadCargo() {
		System.out.println("Unloading Cargo");
	}
}
