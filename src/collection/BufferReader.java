package collection;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class BufferReader {
	public static void main(String[] args) throws IOException {

		        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		        System.out.print("Enter your name:");
		        String name = br.readLine();

		        System.out.print("Enter your age:");
		        int age = Integer.parseInt(br.readLine());

		        System.out.println("Hello, " + name + "! you are " + age + " years old.");
		    }
		


	}


