package test;

public class Thread_practice {

	public static void main(String[] args) {
		System.out.println("Thread1");
		Task t1=new Task("Thread1");
		Thread ta=new Thread(t1);            //start method on different thread
		ta.start();
		t1.increase();
//		t1.start();
		System.out.println("Thread2");
		Task t2=new Task("Thread2");
		Thread tb=new Thread(t2); 
		tb.start();
//		t2.start();
		t2.increase();
		
		

	}

}






//class Task extends Thread {
class Task implements Runnable{
	String name;
	public Task(String name) {
		this.name=name;
	}
	@Override
	public void run() {
		Thread.currentThread().setName(this.name);
		for(int i=0;i<4;i++) {
			System.out.println("i="+i+Thread.currentThread().getName());
		}
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
public synchronized int increase() {
	int val=0;
	val+=1;
	return val;
}

	
}



//thread is a process
// we cannot again start thread for same obj
// to make thread run for long time use thread.sleep method