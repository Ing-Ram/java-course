package hw2;
import java.util.Comparator;

public class AirplaneComparator implements Comparator<Airplane> {

	
	
	@Override
	public int compare(Airplane a1, Airplane a2) {
		
		return a1.getTailNumber().compareTo(a2.getTailNumber());
	}
}
