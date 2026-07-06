package test;

import java.util.Scanner;

public class DivideByZero {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		try {
			System.out.println("Enter numerator:");
			int n=sc.nextInt();
			System.out.println("Enter denominator:");
			int d=sc.nextInt();
			int result=n/d;
			System.out.println("Result:"+result);
			
			
		}
		catch (ArithmeticException e) {
            // handle divide by zero
            System.out.println("Division by zero is not possible");
		}
		catch(Exception e){
			System.out.println(e);
			
		}
		sc.close();

	}

}
