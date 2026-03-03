package introduction;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class javapractise {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<String> names = new ArrayList<>();
		names.add("Ankit");
		names.add("Mohit");
		names.add("ravi");
		names.add("Amrish");
		names.add("Rosita");
		names.add("Atlanta");
		
		
//	Collections.reverse(names);    //reverse string in collections framework
//	for (String name:names)
//	
//	{
//	System.out.println(name);	
//	}
	
//	for (int i=names.size()-1;i >= 0; i--) // print array all strings in reverse order from loop 
//	{
//		System.out.println(names.get(i));
//	}
//		
		
	for (int i =0; i<names.size();i++)   //pring arrays loop all strings 
		System.out.println(names.get(i));
		
		
	}

}
