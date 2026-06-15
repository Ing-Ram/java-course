package hw1;
import java.util.ArrayList;
import java.util.Collections;

public class AirplaneTester {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//  (String tailNumber, String modelNumber, int numPassengers, double fuelLoad, String origin, int maxLoad)
	
	Airplane Air1 = new PassengerAirplane("NAA243", "Boeing7778", 200, 30000.0, "DFW", 6500);
	System.out.println(Air1);
	
	Airplane Air2 = new PassengerAirplane("A6EDA", "AirbusA380", 425, 45000.50, "DWC", 6500);
	System.out.println(Air2);
	
	//System.out.println(Air2.safeToTakeOff());
	
	Airplane Air3 = new CargoAirplane("NFX123", "Boeing777F", 4, 18000.85, "ATD", 4400);
	Airplane dupAir3 = new CargoAirplane("NFX123", "Boeing777F", 4, 18000.85, "ATD", 4400);
	System.out.println("\nTesting equality for Air3 and dupAir3 is:" + Air3.equals(dupAir3));
	
	System.out.println("Testing Cargo to display average across x boxes "+((CargoAirplane) Air3).displayNumOfParcelWT(2000)+ " lbs\n");
	
	System.out.print("Testing Cargo unload: ");
	((CargoAirplane)Air3).unloadCargo();

	//  (String tailNumber, String modelNumber, int numPassengers, double fuelLoad, String origin, int maxLoad, String owner, boolean massageTable)
	PrivateAirplane Air4 = new PrivateAirplane("N236MJ", "G650ER", 4, 10000.50, "PBI", 4400, "Michael Jordan", true);
	System.out.println(Air4);
	
	
	//Air1.safeToTakeOff();
	System.out.println("\nTesting Air 1 Safe To Take Off method: " + Air1.safeToTakeOff() + "\n");
	
	//Air4.safeToTakeOff();
	System.out.println("\nTesting Air 4 Safe To Take Off method: " + Air4.safeToTakeOff() + "\n");
	
	
	//Air4.massageTableSetup();
	
	System.out.println("Testing number of VIP:" + Air4.numVIP());
	Air1.showNumPassengers();
	
	System.out.println("Test objects: Air4 against Airplane parent class:" + (Air4 instanceof Airplane ) );
	
	System.out.println("Testing Air 1 Max Speed:" + ((PassengerAirplane) Air1).displayMaxSpeed() + " mph. \n");
	
	ArrayList<Airplane> airplane_list = new ArrayList<>();
	airplane_list.add(Air4);
	airplane_list.add(Air1);
	airplane_list.add(Air3);
	
	System.out.println("Testing Airplane list" + airplane_list.toString());
	
	Collections.sort(airplane_list);
	
	System.out.println("Testing compare to method after sorting:" + airplane_list.toString());
	

	System.out.println("Count the number of planes " + Airplane.getAirplaneCount());
	
	
//	Airplane PassengerP = AirplaneFactory.newAirplane("Commercial", "WW345", "Boeing777");
//	//PassengerP.takeOff();
//	
//
//	
//	
//	System.out.println("Testing factory list:");
//	ArrayList<Airplane> factoryList = new ArrayList<>();
//	factoryList.add(PassengerP);
//	factoryList.add(AirplaneFactory.newAirplane("Cargo","WD999","BigOlePLANE"));
//	factoryList.add(AirplaneFactory.newAirplane("private", "PQ876", "SS769"));
//	
//	for(Airplane plane: factoryList) {
//		System.out.print(plane.toString());
//	}
//	
//	// M3 HOMEWORK ENUM
//	CargoAirplane hazardPlane = new CargoAirplane("HZ001", "Boeing747F", CargoAirplane.CargoType.HAZARDOUS);
//	System.out.println(hazardPlane);
//	// M3 HOMEWORK ENUM USE
//	PassengerAirplane businessPlane = new PassengerAirplane("BA101", "AirbusA320", 150, 20000.0, "LHR", 5000, PassengerAirplane.CabinClass.BUSINESS);
//	System.out.println(businessPlane);
//	// M3 USING COMPARATOR
//	Collections.sort(airplane_list, new AirplaneComparator());
//	System.out.println("Sorted by tail number: " + airplane_list.toString());
//	
	
	}	
}
