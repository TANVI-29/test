package test;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class Consumer_queue implements Runnable {

    BlockingQueue<Integer> prod_list = null;
    int prod_no;

    public Consumer_queue(BlockingQueue<Integer> prod_list) {
        this.prod_list = prod_list;
    }

    public void TakeProduct(int prod_no) throws InterruptedException {

        // Automatically waits if queue is empty
        int item = prod_list.take();

        Thread.sleep(700);  // simulate consuming time
        System.out.println("Taken Product: " + item);
    }

    @Override
    public void run() {
        while (true) {
            try {
                TakeProduct(prod_no);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
