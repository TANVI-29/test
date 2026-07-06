package test;

public class Methods {

	public static void main(String[] args) {
		System.out.println("Hello");               // println is method  
		printSomething();                         // calling method without an argument
		printName("Sneha");                      // method with argument
		printSomething(20); 
		System.out.println("Welcome"); 
		MethodsNew.printOutside();                 // outside Methods class
	}
	
	public static void printSomething() {
		System.out.println("I am Tanvi"); 
	}
	
	public static void printSomething(int age) {
		System.out.println("My age is "+age); 
	}
	
	public static void printName(String name) {
		System.out.println("I am "+name); 
	}
}

//  void: return type of method
//  out: variable
// public: access modifier helps in visibility of function, function can be accessed by each and every class inside program
// private: method can be used only inside this class, cannot be called in another class
// private class cannot have public methods
// if we have not written anything before class means it is private
// string[] args: used when we want to run code using cmd
// static: static methods part of class
// for non static method we need to create object