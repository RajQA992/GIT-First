package introduction;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class javabrushup2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr2 = {1,2,3,4,5,6,8,10,12,14};
		
//		for(int i=0;i<arr2.length;i++)
//		{
//		if (arr2[i] % 2 == 0)
//		{
//			System.out.println(arr2[i]);
//		}
//		}
		
		ArrayList<String> a = new ArrayList<String>();
		a.add("rahul");
		a.add("shetty");
		a.add("academy");
		
//		System.out.println(a.get(0));
//		for(int i =0;i<a.size();i++)
//		{
//			System.out.println(a.get(i));
//		}
		//items  is present in Arraylist
	     System.out.println(a.contains("shetty"));
		String[] name = {"india","Australia","SA"};
		List<String> nameArrayList=Arrays.asList(name);
	  //  nameArrayList.contains ("india");
		System.out.println(nameArrayList.contains ("india"));
		
		
		

	}
	

	

}
