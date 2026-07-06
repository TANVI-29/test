package test;

public class Array {
	public static void main(String[] args) {

//    STATIC ARRAY
	int arr[]= {6,4,1,5,7};

   for(int i=0;i<arr.length;i++) {
	System.out.println(arr[i]);
	}

//	System.out.println(arr[3]);
//	arr[3]=2;
//	System.out.println(arr[3]);
//	System.out.println("length of array:"+arr.length);
   
//   DYNAMIC ARRAY
//	int new_arr[]=new int[5];
//	new_arr[0]=3;
//	System.out.println(new_arr[0]);
//	
//	
//	String arr1[]= {"Tanvi","Tanya","Tushar","Umar"};
//	for(int i=0;i<arr1.length;i++) {
//	System.out.println(arr1[i]);
//	}
	}
}


//
//
////      ASSIGNMENT QUESTION
//
//package test;
//import java.util.Scanner;
//public class Array {
//	public static void main(String[] args) {
//    int arr[]=new int[5];
//    Scanner sc=new Scanner(System.in);
//    int largest, smallest;
//    int sum=0,avg;
//    
//// Assigning values to array
//    System.out.println("Enter elements:");
//    for(int i=0;i<arr.length;i++) {
//    	arr[i]=sc.nextInt();
//    	
//    	sum=sum+arr[i];
//    	
//    }
//    sc.close();
//    largest=arr[0];
//	smallest=arr[0];
////  finding largest and smallest
//    for(int j=1;j<arr.length;j++) {	
//    		if (arr[j]< smallest)  {
//    		
//    			smallest=arr[j];
//    		}
//    		if (arr[j]>largest) {
//    			largest=arr[j];
//    		}
//    }
////    Calculating sum and average
//    System.out.println("Total sum of array elements:"+sum);
//    avg=sum/arr.length;
//    System.out.println("Average of array elements:"+avg);
//    System.out.println("Largest element:"+largest);
//    System.out.println("Smallest element:"+smallest);
//	}
//}


// stored in continuos manner