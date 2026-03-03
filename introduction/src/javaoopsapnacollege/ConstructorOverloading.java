package javaoopsapnacollege;


class Geeks {
	
	Geeks (String name)
	{
		System.out.println("Constructor with name " +name);
	}
	
	Geeks (String name, int age)
	{
		System.out.println("Constructor with name " +name+ "Constructor age " +age);
		
	}
	Geeks (long id, int age)
	{
		System.out.println("Constructor with id " +id+ " Constructor age " +age);
		
	}
}




public class ConstructorOverloading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Geeks g1 = new Geeks("Rohit");
		
		Geeks g2 = new Geeks("Winner ", 27);
		
		Geeks g3 = new Geeks(2027, 28);
		 
			
		
		
		
		
	}

}
