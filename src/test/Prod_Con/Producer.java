package test;
import java.util.*;
public class Producer implements Runnable{
	ArrayList<Integer> prod_list=null;
	int limit=5;
	int prod_no;
	public Producer(ArrayList<Integer> prod_list) {
		this.prod_list=prod_list;
	}
	public void SeeProduct(int prod_no) throws InterruptedException {
		synchronized(prod_list) {
			while(prod_list.size()==limit) {
				System.out.println("Demand overload!");
				prod_list.wait();
			}
		}
		synchronized(prod_list) {
			System.out.println("New Product:"+prod_no);
			prod_list.add(prod_no);
			Thread.sleep(100);
			prod_list.notify();
		}
	}
	@Override
	public void run() {
		while(true) {
			try {
				SeeProduct(prod_no);
			    prod_no++;
			    }
			catch(InterruptedException e){
				e.printStackTrace();
				
			}
		}
		
	}
	
	

}




