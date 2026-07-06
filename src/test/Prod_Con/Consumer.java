package test;
import java.util.*;
public class Consumer implements Runnable{
	ArrayList<Integer> prod_list=null;
	int limit=5;
	int prod_no;
	public Consumer(ArrayList<Integer> prod_list) {
		this.prod_list=prod_list;
	}
	public void TakeProduct(int prod_no) throws InterruptedException {
		synchronized(prod_list) {
			while(prod_list.isEmpty()) {
				System.out.println("No products to take!");
				prod_list.wait();			
			}
		}
		synchronized(prod_list) {
			Thread.sleep(5000);
			System.out.println("Taken Product:"+prod_list.remove(0));
			prod_list.notify();
		}
		}
	@Override
	public void run() {
		while(true) {
			try {
				TakeProduct(prod_no);
			    }
			catch(InterruptedException e){
				e.printStackTrace();
				
			}
		}
		
	}
	
	
	}

