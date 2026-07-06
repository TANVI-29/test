package io;

import java.util.*;

public class Iterator {

	public static void main(String[] args) {
		 ArrayList<String> list = new ArrayList<>();

	        list.add("Apple");
	        list.add("Mango");
	        list.add("Banana");

	        Iterator<String> it = list.iterator();

	        while (it.hasNext()) {
	            System.out.println(it.next());
	        }

	}

}
