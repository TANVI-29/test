//package test;
//
//public class Testing {
//
//	public static void main(String[] args) {
//		
//          int x;                           // 2^31
//          x=4;
//          int e=2;
//          System.out.println(x+e);
//          
//          long a=470000000L;              // 2^63     should be add L orelse it assumes int
//          System.out.println(a+2); 
//          
//          short c=47;                    // 2^16
//          System.out.println(c+2); 
//          
//          byte y=47;                     // 2^7
//          System.out.println(y+2); 
//          
//          double b=4.77;                 //2^
//          System.out.println(b+2); 
//          
//          x=2;
//          System.out.println(x+2);
//          
//          String name="Tanvi";
//          System.out.println("name:"+name);
//          
//          String surname="Chiman";
//          System.out.println("Full name:"+name+" "+surname);
//          
//          boolean h=true;
//          System.out.println(h); 
//          
//          
//          char s='f';
//          System.out.println(s); 
//          
//          
//          
//          
//	}
//
//}


//  ASSIGNMENT QUESTION

package test;

public class Testing {

	public static void main(String[] args) {
		int x=3;                       
        int y=2;
        double a=45.23;
        double b=23.78;
        char c='f';
        boolean h=true;
        
        int sum=x+y;             // Integer Sum
        int difference=x-y;     // Integer Differene
        int product=x*y;        // Integer Product
        double total=a+b;        // Double sum
       
       System.out.println("Integer Sum:"+sum);
       System.out.println("Integer difference:"+difference);
       System.out.println("Integer product:"+product);
       System.out.println("Double Sum:"+total);
       System.out.println("Character:"+c);
       System.out.println("Boolean:"+h);
          
//     STRING CONCATENATION
        String name="Tanvi";
        System.out.println("name:"+name);
      
       String surname="Chiman";
       System.out.println("Full name:"+name+" "+surname);     
	}
}
	

