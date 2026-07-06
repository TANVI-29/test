package project;
import java.util.Objects;

public class SmartPhone {
	String model;
	int price;
	String color;
	public SmartPhone(String model, int price, String color) {
		this.model=model;
		this.price=price;
		this.color=color;
	}
	
	@Override
	public String toString() {
		return this.model +" " +this.color+" " + this.price;
		
	}

}
