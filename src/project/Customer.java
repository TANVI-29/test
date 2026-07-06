package project;

public class Customer {
	String name;
	int cash;
	
	public Customer(String name, int cash) {
		this.name=name;
		this.cash=cash;
	}
	
	public void buy(SmartPhone s1) {
		System.out.println("buying smatphone: "+s1);
	}

	@Override
	public String toString() {
		return this.name;
		
	}
}
