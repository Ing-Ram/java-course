import java.util.ArrayList;
import java.util.HashSet;
import java.util.Random;

public class RandomDrawing<T> implements RandomDrawingInterface<T> {
	
	
	private static final String EMPTY_DRAWING_MSG = "None Drawing here!";
	
	
	private final ArrayList<T> entries;
	private final HashSet<T> setEntries;
	
	
	private final boolean allowDuplicates;
	
	private final Random random;
	
	
	public RandomDrawing(boolean allowDuplicates) {
		this.allowDuplicates = allowDuplicates;
		this.setEntries = new HashSet<>();
		this.entries = new ArrayList<>();
		this.random = new Random();
	}
	
	

	@Override
	public boolean addEntry(T entry) {
		// TODO Auto-generated method stub
		if (entry == null) {
			return false;
		}
		
		if(!allowDuplicates && setEntries.contains(entry)) {
			return false;
		}
		
		
		entries.add(entry);
		setEntries.add(entry);
		return true;
	}

	@Override
	public T selectWinner(boolean removeWinner) {
		// TODO Auto-generated method stub
		if (isEmpty()) {
			return null;
			
		}
		
		int winnerIndex = random.nextInt(entries.size());
		
		T winner = entries.get(winnerIndex);
		
		if(removeWinner) {
			removeEntryAt(winnerIndex, winner);
		}
		
		return winner;
	}

	@Override
	public int size() {
		// TODO Auto-generated method stub
		return entries.size();
	}

	@Override
	public boolean allowsDuplicates() {
		// TODO Auto-generated method stub
		
		return allowDuplicates;
	}

	@Override
	public void displayEntries() {
		// TODO Auto-generated method stub
		if (isEmpty()) {
            System.out.println(EMPTY_DRAWING_MSG);
            return;
        }
 
        System.out.println("=== Drawing Entries (" + entries.size() + " total) ===");
        for (int i = 0; i < entries.size(); i++) {
            System.out.println((i + 1) + ". " + entries.get(i));
        }
        System.out.println("=====================================");
		
	}
	
	public boolean isEmpty() {
		
		return entries.isEmpty();
	}
	
	
	
	
	private void removeEntryAt(int index, T entry) {
		entries.remove(index);
		 
        if (!entries.contains(entry)) {
            setEntries.remove(entry);
        }
		
	}

}
