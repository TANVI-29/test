package collection;

import java.util.ArrayList;
import java.util.Objects;

public class CustomLists {
	String b_name;
	String model;
	int price;
	
	public CustomLists(String b_name,String model,int price) {
		this.b_name=b_name;
		this.model=model;
		this.price=price;
		
	}
	
		@Override
		public String toString() {
			return b_name+" "+model+" "+price;
		}

		@Override
		public int hashCode() {
			return Objects.hash(b_name, model, price);
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			CustomLists other = (CustomLists) obj;
			return Objects.equals(b_name, other.b_name) && Objects.equals(model, other.model) && price == other.price;
		}
	

}


// if hashcode of two objects are same they are treated as same
