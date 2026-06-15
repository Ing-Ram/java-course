package hw1;
public class PassengerAirplane extends Airplane{
	

	private int MAX_SPEED = 600;
	
	// M3 HOMEWORK ENUM USE
	private CabinClass cabinClass;
	
	// M3 HOMEWORK ENUM
	public enum CabinClass {
		ECONOMY(false),
		BUSINESS(true),
		FIRST(true);
		
		private boolean freeLunch;
		
		private CabinClass(boolean freeLunch) {
			this.setFreeLunch(freeLunch);
		}

		public boolean isFreeLunch() {
			return freeLunch;
		}

		public void setFreeLunch(boolean freeLunch) {
			this.freeLunch = freeLunch;
		}
		
		@Override
		public String toString() {
			String mealString = isFreeLunch() ? "Meal included" : "No meal included";
			return name() + " - " + mealString;
		}
	}
	
	
	public PassengerAirplane(String tailNumber, String modelNumber, int numPassengers, double fuelLoad, String origin, int maxLoad) {
		super(tailNumber, modelNumber, numPassengers, fuelLoad, origin, maxLoad);
		
	}
	
	// M3 HOMEWORK ENUM USE
	public PassengerAirplane(String tailNumber, String modelNumber, int numPassengers, double fuelLoad, String origin, int maxLoad, CabinClass cabinClass) {
		super(tailNumber, modelNumber, numPassengers, fuelLoad, origin, maxLoad);
		this.cabinClass = cabinClass;
	}
	
	
	public PassengerAirplane(String tailNumber, String modelNumber) {
//		super(tailNumber, modelNumber, numPassengers, fuelLoad, origin, maxLoad);	
		super(tailNumber, modelNumber, DEFAULT_NUM_PASSENGERS, DEFAULT_FUEL_LOAD, DEFAULT_ORIGIN_STRING,DEFAULT_MAX_LOAD);	
	}
	
	@Override
	public void takeOff() {
		System.out.println("Takeing off");
		
	}
	
	public int displayMaxSpeed() {
		
		return MAX_SPEED;
	}
	
	
	
	
	// M3 HOMEWORK ENUM USE
	@Override
	public String toString() {
		return "Passenger " + super.toString() + " Cabin Class: " + cabinClass +"\n";
	}
}