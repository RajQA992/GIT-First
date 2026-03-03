package introduction;

public class javapractise2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Reverse a word in string create java code for this question in learning purpose
		
//		 String name = "RAJENDER";
//
//	        StringBuilder sb = new StringBuilder(name);
//	        sb.reverse();
//
//	      System.out.println(sb);
		
		 
		 
//		 for (int i = name.length() - 1; i >= 0; i--) 
//		 {
//			 System.out.print(name.charAt(i));
//			// System.out.println(name.charAt(i));  //use this if you want to print in char 
//	        }

		// How do you swap two numbers without using a third variable in java
		
//	      int a = 10;
//	        int b = 20;
//
//	        System.out.println("Before swap: a = " + a + ", b = " + b);
//	       a = a+b;   //a become 30
//	       b = a-b;   // b become 10 
//	       a = a-b;   // a become 20
//	       System.out.println("after swap: a = " + a + ", b = " + b);
	    	
	       
	       //Write a program to check if a vowel is present in java
	       
	       String input = "Automation";
	       int count = 0;

	        for (char ch : input.toLowerCase().toCharArray())
	        {
	            if ("aeiou".indexOf(ch) >=0) 
	            {
	                System.out.print(ch + " ");
	                count++;
	               
	            }
	            
	           
	        }
//	        System.out.println("");
	     System.out.println("Total vowels: " + count);		
		
//		String input = "Automation";
//		int count = 0;
//		
//		for (char ch : input.toLowerCase().toCharArray())
//		{
//			if ("aeiou".indexOf(ch)>=0)
//			{
//				System.out.print(ch + " ");
//				count++;
//			}
//			
//			
//		}
//		System.out.println("Total Vowels "+ count);
//		
//		
		
		
		
		
		
		
	}

}
