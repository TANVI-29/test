package test;

public class MyString {

	public static void main(String[] args) {
		String a="Hello my name is Tanvi";
		System.out.println(a.length());
		System.out.println(a.charAt(2));
		System.out.println(a.substring(2,6));
		System.out.println(a.indexOf("name"));
		System.out.println(a.lastIndexOf("name"));
		
		if(a.equals("Hello")) {
			System.out.println("It is equal");
		}
		else {
			System.out.println("Not equal");
		}

	}

}



// is is not primitive data type
// we can not use (a=="Hello")
// we have to use a.equals("Hello")