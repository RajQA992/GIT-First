package sdetpavansir;

interface Shape
{
	int Lenght = 10;  //final & static
	int Width = 20;   // final static
	
	void circle (); //abstract method
	
	default void square ()
	{
		System.out.println ("this is square -default method");
	}
	static void rectangle ()
	{
		System.out.println ("this is rectangle -static method");
	}
}


public  class Interfacedemo implements Shape 
{

	 public void circle()
	{
		System.out.println ("this is circle -abstract method..");
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Interfacedemo idobj = new Interfacedemo();
		idobj.circle();     //abstract method
		idobj.square();     //default
		Shape.rectangle();  //static method can directly access from interface name 
	}

}
