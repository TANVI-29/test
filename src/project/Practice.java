package project;

import java.io.IOException;
public class Practice {

	public static void main(String[] args) throws IOException {
		SmartPhone s1=new SmartPhone("galaxy",45000,"red");
		SmartPhone s2=new SmartPhone("iphone 11",500000,"white");
		SmartPhone s3=new SmartPhone("nokia",3490000,"black");
		SmartPhone s4=new SmartPhone("samsung",86000,"rosepink");
		
		Employee e1=new Employee("John",1);
		Employee e2=new Employee("Alice",2);
		Employee e3=new Employee("Bob",3);
		Employee e4=new Employee("Mike",4);
		
		Customer c1=new Customer("Harsh",340000);
		Customer c2=new Customer("Diya",983000);
		Customer c3=new Customer("Priya",66700);
		Customer c4=new Customer("Riya",56000);
		
		c1.buy(s1);
		e1.sellPhone(c1, s1);
		
		c3.buy(s4);
		e3.sellPhone(c3, s4);
	}

}
