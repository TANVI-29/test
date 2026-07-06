package project;

public class Employee {
	String name;
	int id;
	
	public Employee(String name, int id) {
		this.name=name;
		this.id=id;
		
	}
	
	public void sellPhone(Customer c,SmartPhone s) {
		if (c.cash>s.price) {
			System.out.println("sold to customer: "+c);
		}
		else {
			emi(s);
		}
		
	}
	
	public void emi(SmartPhone s) {
		double emi=(s.price*1.0)/12.0;
		System.out.println("emi:"+emi);
	}
	

}
