package test;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Input_Exception {

	public static void main(String[] args) {
    
		
		Scanner sc=new Scanner(System.in);
		try{
			System.out.println("Enter your fullname:");
			String Fullname=sc.nextLine();
			System.out.println("Enter your filename:");
			String Filename=sc.nextLine();
			
			try(FileWriter fw=new FileWriter(Filename,true)){
				fw.write(Fullname + "\n");  
                System.out.println("name added successfully!");
			}
			
			System.out.println("File content:");
			try (Scanner fileScanner = new Scanner(new File(Filename))) {
			    while (fileScanner.hasNextLine()) {
			        System.out.println(fileScanner.nextLine());
			    }
			}
			
		}
		catch (IOException e) {
            System.out.println(" error occurred: " + e.getMessage());
        }

        sc.close();
		

	}

}
