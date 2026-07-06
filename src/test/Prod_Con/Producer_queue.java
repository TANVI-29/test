package test;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class Producer_queue implements Runnable {

    BlockingQueue<Integer> prod_list = null;
    int limit = 5;
    int prod_no;

    public Producer_queue(BlockingQueue<Integer> prod_list) {
        this.prod_list = prod_list;
    }

    public void SeeProduct(int prod_no) throws InterruptedException {
        System.out.println("New Product: " + prod_no);

        // Automatically waits if queue is full
        prod_list.put(prod_no);

        Thread.sleep(500);  // simulate production time
    }

    @Override
    public void run() {
        while (true) {
            try {
                SeeProduct(prod_no);
                prod_no++;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
