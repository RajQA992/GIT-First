package sdetpavansir;

public class Animal {
	
	String color= "white";
	

}

class Dog extends Animal
{
	
	String color = "Black";
	void displaycolor()
	{
		System.out.println(super.color);
	}
}