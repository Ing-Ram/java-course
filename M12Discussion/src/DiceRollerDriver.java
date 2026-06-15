import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public class DiceRollerDriver {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		final int NUM_OF_THREADS = 100;
		final int ROLLS_PER_THREAD = 100_000;
		
		List<DiceRoller> rollers = new ArrayList<>();
		List<Thread> threads = new ArrayList<>();
		
		
		for (int i =0; i < NUM_OF_THREADS; i++) {
			DiceRoller roller = new DiceRoller(ROLLS_PER_THREAD);
			Thread thread = new Thread(roller, "DiceRoller number: " + (i+1));
			rollers.add(roller);
			threads.add(thread);
			thread.start();
			
		}
		
		for (Thread thread: threads) {
			thread.join();
		}
		
	
		int[] doubleCounts = rollers.stream()
		        .mapToInt(DiceRoller::getDoublesCount)
		        .toArray();
		
		
		int min = Arrays.stream(doubleCounts).min().getAsInt();
		int max = Arrays.stream(doubleCounts).max().getAsInt();
		double avg = Arrays.stream(doubleCounts).average().getAsDouble();
		
		System.out.printf("Threads run    : %d%n", doubleCounts.length);
        System.out.printf("Rolls per thread: %,d%n", ROLLS_PER_THREAD);
        System.out.printf("Minimum doubles: %d%n", min);
        System.out.printf("Maximum doubles: %d%n", max);
        System.out.printf("Average doubles: %.2f%n", avg);
//        System.out.printf("Average rate   : %.2f%%%n", (avg / ROLLS_PER_THREAD) * 100);
        

	}

}
