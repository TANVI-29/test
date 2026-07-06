package test;


import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class InputOutput {

//	public static void main(String[] args) throws FileNotFoundException {
//		
//
//		File f1=new File("/test/src/testing.txt");   //create file 
//////		Scanner sc=new Scanner(System.in);     // take input from user by in
//////		System.out.println("Enter name:");
//////		String str=sc.nextLine();
//////		System.out.println(str);
//		Scanner sc=new Scanner(f1);
//		while(sc.hasNext()) {
//			
//			String s=sc.next();
//			System.out.println(s);
//		}
		
		
		
		
	public static void main(String[] args) {
			

			File f1=new File("/test/src/testing.txt");   //create file 
		
		Scanner sc;
		try {
			sc = new Scanner(f1);
			
			while(sc.hasNext()) {
				
				String s=sc.next();
				System.out.println(s);
			}
			
		} 
		catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			System.out.println("File not found");
			e.printStackTrace();
		}
		

		
		 Utility u1=new Utility();
		 try {
			int sol=u1.Multiply(4);
			System.out.println(sol);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	
	
	

}

