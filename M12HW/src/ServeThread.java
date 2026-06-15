public class ServeThread extends Thread {
    
    private FoodQueue foodQueue;
    private int totalFoodsServed = 0;

    public ServeThread(FoodQueue foodQueue, int totalFoodsServed) {
        this.foodQueue = foodQueue;
        this.totalFoodsServed = totalFoodsServed;           
    }


    
    @Override
    public void run() {
        System.out.println("SERVER READY");
        int served = 0;
        while(served < totalFoodsServed) {
            try {
                Food food = foodQueue.take();
                System.out.println("SERVER STARTING: " + food);
                Thread.sleep(food.getServeTime() * 1000L);
                System.out.println("SERVER ENDING: " + food);
                served++;


                if (served < totalFoodsServed){
                    System.out.println("SERVER READY");
                }
                
            } catch(InterruptedException ex) {
                return;
            }
        }
        // SERVER DONE all food is gone
    }
    
}
