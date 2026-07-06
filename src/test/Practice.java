package test;

import java.util.ArrayList;

public class Practice {

	public static void main(String[] args) {
		GenClass<Integer,String> o1=new GenClass<Integer,String>(56,"dfg"); 
		int x=o1.get1();
		String y=o1.get2();
		System.out.println(x);
		System.out.println(y);
		
//		ArrayList<?>arr1=new ArrayList<>();
//		arr1.add(34);                                          
		
	}

}
