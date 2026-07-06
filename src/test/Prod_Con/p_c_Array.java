package test;
import java.util.*;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CopyOnWriteArrayList;


public class p_c_Array {

	public static void main(String[] args) {
		ArrayBlockingQueue<Integer> prod_list=new ArrayBlockingQueue<>(5);
		Producer_queue p = new Producer_queue(prod_list);
        Consumer_queue c = new Consumer_queue(prod_list);

        Thread t1 = new Thread(p);
        Thread t2 = new Thread(c);

		t1.start();
		t2.start();

	}

}
