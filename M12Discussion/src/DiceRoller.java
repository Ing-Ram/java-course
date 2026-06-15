import java.util.Random;
import java.util.concurrent.ThreadLocalRandom; //WOW!

public class DiceRoller  implements Runnable{
	
	private final int numberOfRolls;
	private int doublesCount;
	public DiceRoller(int numberOfRolls) {
		this.numberOfRolls = numberOfRolls;
		this.doublesCount = 0;
		new Random();
	}



	@Override
	public void run() {
		// TODO Auto-generated method stub
		for(int i = 0; i < numberOfRolls; i++) {
			int dice1 = ThreadLocalRandom.current().nextInt(6) + 1;
			int dice2 = ThreadLocalRandom.current().nextInt(6) + 1;
			
			if (dice1 == dice2) {
				doublesCount++;
			}
		}
		
	}
	
	
	public int getDoublesCount() {
		return doublesCount;
	}
	
	public int getNumberOfRolls() {
		return numberOfRolls;
	}
	

}
