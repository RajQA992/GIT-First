package Introductioncodestepbystep;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class lecture116javastreams {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	ArrayList<String> names = new ArrayList<>();
	names.add("Ankit");
	names.add("Mohit");
	names.add("ravi");
	names.add("Amrish");
	names.add("Rosita");
	names.add("Atlanta");
	
	
//	for (int i = 0; i<names.size();i++)
//	{
//		System.out.println(names.get(i));
//	}
	
	//Java streams
	
	//long c=names.stream().filter(s->s.startsWith("A")).count();
	//System.out.println(c);   //print count which has char A
//	names.stream().filter(s->s.length()>4).forEach(s->System.out.println(s));   //printing names which has more than 4 char
//	names.stream().filter(s->s.endsWith("a")).map(s->s.toUpperCase()).forEach(s->System.out.println(s));  //print upper case
	
	//names.stream().map(s->s.toUpperCase()).forEach(s->System.out.println(s)); // all in upper caseO
	

//	List<String> WD = Arrays.asList("Azhishek", "Rosita", "Negan", "Rick", "Mania", "Azak", "Alan" );
//	WD.stream().filter(s->s.startsWith("A")).sorted().map(s->s.toUpperCase()).forEach(s->System.out.println(s));
		
	


		
		
		
		
	

}
}
