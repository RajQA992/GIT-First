package introduction;

import java.util.ArrayList;

import java.util.stream.IntStream;

public class javapractise4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		for ( int num = 2; num<=100;num++)
//		{
//			boolean isprime = true;
//			
//			{
//				for ( int i = 2; i<=Math.sqrt(num);i++)
//				{
//					if (num%i ==0)
//					{
//						 isprime= false;
//								break;
//					}
//				}
//				if (isprime) {
//				System.out.print(num+ " ");
//				
//			}
//			}
//		
//			
//		
//	}
		
		//Print all odd numbers using java stream
		     IntStream.rangeClosed(2, 100)
         .filter(n -> n % 2 != 0)
         .forEach(n -> System.out.print(n + " "));

}
}