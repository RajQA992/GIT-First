package introduction;

public class CoreJavabrushup1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*
		 * int myNum = 5; String website = "rajender"; char letter = 'r'; double dec =
		 * 5.99; boolean card = true;
		 * 
		 * System.out.println(myNum+"check double");
		 */
		
		//Arrays
		
//		int[] arr = new int[5];
//		arr[0]=1;
//		arr[1]=2;
//		arr[2]=3;
//		arr[3]=4;
//		arr[4]=5;
//		
//		int[] arr2 = {1,2,3,4,5,6};
//		
//		System.out.println(arr2[4]);
//		
//		//for loop
//		
//	for(int i = 0; i< arr2. length; i++)
//{
//	
//	System.out.println(arr2[i]);
//}
		
	String[] name = {"Rajender", "kumar", "Maurya"};
	
	for(int i =0; i<name.length;i++)
	{
		System.out.println(name[i]);
	}
	
    for( String s: name)
  {
	  System.out.println(s);
  }
	}

}
