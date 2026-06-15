package hw2;

public class AirplaneFactory {
	
	
	
	public static Airplane newAirplane(String type,String tailNumber, String id) {
		if(type.equalsIgnoreCase("Commercial")) {
			return new PassengerAirplane(tailNumber, id);
		} else if (type.equalsIgnoreCase("Cargo")) {
			return new CargoAirplane(tailNumber, id);
		} else if (type.equalsIgnoreCase("Private")) {
			return new PrivateAirplane(tailNumber, id);
		}else {
			throw new IllegalArgumentException(type + " is an invalid Airplane type" );
		}
		
	}
	
	
}
