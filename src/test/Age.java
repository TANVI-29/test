package test;

public class Age {
	public static void main(String[] args) {
		 int age=29;
		 boolean hasValidID = true;
		
		 if(age<18) {
			 System.out.println("Not Eligible"); 
		 }
		 else if(age>=18) {
			 if(hasValidID) {
			 System.out.println("Eligible and has a valid ID");
			 }
			 else {			 
				 System.out.println("Eligible but no valid ID");
             }
		 }
		 
	}  

}
