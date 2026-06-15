
public class RandomDrawingCapped<T> extends RandomDrawing<T> {

	private final int cap;
	
	private static final int MINIMUM_CAP = 1;
	
	
	
	
	public RandomDrawingCapped(boolean duplicatesAllowed, int cap){
		super(duplicatesAllowed);
		
		if (cap >= MINIMUM_CAP) {
			this.cap = cap;
		} else {
			this.cap = MINIMUM_CAP;
		}
		
	}
	
	
	@Override
	public boolean addEntry(T entry) {
		// TODO Auto-generated method stub
	    if (size() >= cap) {
	        return false;
	    }
	        return super.addEntry(entry);
	 
	}
	
	public int getCap() {
		return cap;
	}

	



}
