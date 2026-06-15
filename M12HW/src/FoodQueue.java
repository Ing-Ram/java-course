import java.util.LinkedList;
import java.util.Queue;

public class FoodQueue{

    private Queue<Food> foodQueue = new LinkedList<>();
    private int capacity;
    

    public FoodQueue(int capacity) {
        this.capacity = capacity;
    }       


    synchronized public void put(Food food) throws InterruptedException {
        while(foodQueue.size() == capacity) {
            wait();
        }
        foodQueue.add(food);
        notifyAll();
    }



    synchronized public Food take() throws InterruptedException {
        while(foodQueue.isEmpty()) {
            wait();
        }
        Food food = foodQueue.poll();
        notifyAll();
        return food;
    }
    



}
