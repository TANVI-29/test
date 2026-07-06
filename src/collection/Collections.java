package collection;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
public class Collections {
	public static void main(String[] args) {
		// ARRAYLIST
		ArrayList<String> cities=new ArrayList<String>();
	    cities.add("Panvel");
		cities.add("Thane");
		cities.add("Nerul");
		for(String city:cities) {
			System.out.println(city);
	}System.out.println("--------------------------------------------------------");
		
	//  LINKLIST
		LinkedList<Integer>marks=new LinkedList<Integer>();
		marks.add(56);
		marks.add(89);
		marks.add(94);
		marks.add(56);
		for(Integer x:marks) {
			System.out.println(x);

	    }System.out.println("--------------------------------------------------------");
		
//		HASHSET
		HashSet<Integer> id=new HashSet<Integer>();
		id.add(4);
		id.add(2);
		id.add(8);
		id.add(2);
		
		for(Integer x:id) {
			System.out.println(x);
		}
		
		
		
		System.out.println("--------------------------------------------------------");
		
//		// ARRAYLIST
//		ArrayList<String> arr=new ArrayList<String>();
//		arr.add("Tanvi");     //0
//		arr.add("Shreya");          //1
//		
//		System.out.println(arr.get(0));
//		arr.remove(0);
//		System.out.println(arr);
//		System.out.println("--------------------------------------------------------------------------------------------------------");
//
//		
//		
//	//  LINKLIST
//		LinkedList<Integer>l1=new LinkedList<Integer>();
//		l1.add(6);
//		l1.add(3);
//		l1.add(2);
//		l1.add(3);
//		l1.remove(0);
//		for(int x:l1) {
//			System.out.println(x);
//			
//			
//		}
//		
//		System.out.println("--------------------------------------------------------------------------------------------------------");
//
//		
//		ArrayList<String> fruits=new ArrayList<String>();
//		fruits.add("Apple");
//		fruits.add("Mango");
//		fruits.add("Kiwi");
//		
//		for(int i=0;i<fruits.size();i++) {
//			System.out.println(fruits.get(i));
//		}
////		
////		for each loop
//		
//		for(String fruit:fruits) {
//			System.out.println(fruit);
//
//	}
//		System.out.println("--------------------------------------------------------------------------------------------------------");
//
//	
//		
//		
////		ArrayList using custom classes
//		ArrayList<CustomLists> ph1=new ArrayList<CustomLists>();
//		ph1.add(new CustomLists("Samsung","GJDK",2300000));   // hashcode will be printed not actual value        
//		
//		for(CustomLists ph:ph1) {
//			System.out.println(ph);
//
//	}
//		System.out.println("--------------------------------------------------------------------------------------------------------");
//		
////		HASHSET
//		HashSet<Integer> set=new HashSet<Integer>();
//		set.add(4);
//		set.add(2);
//		set.add(8);
//		set.add(2);
//		
//		for(Integer x:set) {
//			System.out.println(x);
//		}
//		
//		System.out.println("--------------------------------------------------------------------------------------------------------");
//		LinkedHashSet<String> ls=new LinkedHashSet<String>();
//		ls.add("Mango");
//		ls.add("Grapes");
//		ls.add("Kiwi");
//		ls.add("Mango");
//		for(String x:ls) {
//			System.out.println(x);
//		}
//	
//		
//		System.out.println("--------------------------------------------------------------------------------------------------------");
//		
//		HashSet<CustomLists> set1=new HashSet<CustomLists>();
//		set1.add(new CustomLists("Iphone","hfgh",4500000));
//		set1.add(new CustomLists("Iphone","hfgh",4500000));
//		for(CustomLists x:set1) {
//			System.out.println(x);
//		}
		
		System.out.println("--------------------------------------------------------------------------------------------------------");
//		
		
		System.out.println("--------------------------------------------------------------------------------------------------------");
//		
		
		
		
//		custom comparators
		ArrayList<Integer> x=new ArrayList();
		ArrayList<Integer> y=new ArrayList();
		x.add(6);
		x.add(3);
		x.add(7);
	x.add(566);
	x.add(4);
		y.add(6);
		y.add(4);
		y.add(9);
		
		
		x.addAll(y);
		x.retainAll(y);
		System.out.println(x);
		y.removeAll(x);
		System.out.println(x);
		System.out.println(y);
		
		x.clear();
		System.out.println(x);
		System.out.println(x.contains(5));
		System.out.println(x.isEmpty());
		
		
		
		
	}
	

}


//  new CustomLists("Samsung","GJDK",2300000)-> to create object

// primitive datatypes are not allowed in collection thats why integer is written not int


// ArrayList: allows duplicates, elements are stored in order, elements are accessed using index, implements list interface
// LinkList: allows duplicates, elements are stored in order, implements list and dequeue interface
// HashSet: items not in order, no duplicates are allowed, cannot access by index





