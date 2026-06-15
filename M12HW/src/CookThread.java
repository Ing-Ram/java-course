import java.util.List;
public class CookThread extends Thread {
    
    private List<Food> foodList;
    private FoodQueue foodQueue;

    public CookThread(List<Food> foodList, FoodQueue foodQueue) {
        this.foodList = foodList;
        this.foodQueue = foodQueue;
    }
    
    @Override
    public void run() {
        System.out.println("COOK READY");
        for(Food food : foodList) {
            try {
                System.out.println("COOK STARTING: " + food);
                Thread.sleep(food.getCookTime() * 1000L);
                System.out.println("COOK ENDING: " + food);

                foodQueue.put(food);
                System.out.println("COOK READY");
            } catch(InterruptedException ex) {
                return;
            }
            
        }
        // COOK DONE
    }
}
