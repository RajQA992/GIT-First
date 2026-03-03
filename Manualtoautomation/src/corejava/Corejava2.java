package corejava;

import java.util.ArrayList;

public class Corejava2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//int[] arr2 = {1,2,3,4,5,6,7,8,9,10};
//
//for (int i=0;i<arr2.length; i++)
//{
//	if (arr2[i]%2==0)
//	{
//		System.out.println(arr2[i]);
//		break;
//	}
//	else
//	{
//		System.out.println(arr2[i] + " not equal to 2");
//	}
//		
//		
//}
	ArrayList<String> a = new ArrayList<String>();
	a.add("Tony");
	a.add("starc");
	a.add("chris");
	for (int i=0; i<a.size(); i++)
	{
		System.out.println(a.get(i));
	}
	
	for (String s : a)
	{
		System.out.println(s);
		}		

		
	
	
//String s = "Tony Starc Ironman";
//String[] Splittedstring = s.split("Starc");
//System.out.println(Splittedstring[0]);
////System.out.println(Splittedstring[1]);
////Splittedstring[1].trim();
//System.out.println(Splittedstring[1].trim());
//
//for (int a=s.length()-1; a>=0;a--)
//{ 
//	System.out.println(s.charAt(a));
//	
//}
//	



	}

}
