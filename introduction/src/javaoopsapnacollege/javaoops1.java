package javaoopsapnacollege;

class Pen {
	
	String Color;
	String type;

	
	public void write()
	{
		System.out.println("write something");
	}
	public void printColor()
	{
		System.out.println(this.Color);
	}
}

	class Student{
		String name;
		int Age;
		
		public void printInfo()
		{
			System.out.println(this.name);
			System.out.println(this.Age);
		}
	
	
//		Student()
//		{
//			System.out.println("Constructor called");
//		}
		Student (String naame, int year)  // parameterized constructor
		{
		this.name = naame;
		this.Age = year;
		}
		
	}
	
	
	
	
	
	



public class javaoops1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//	Pen pen1 = new Pen();
//	pen1.Color = "Blue";
//	pen1.type =  "gel point";
//
//
//  Pen pen2 =  new Pen();
//  pen2.Color = "Black";
//  pen2.type  = "Ball point pen";
//  
//pen1.printColor();
//		pen2.printColor();
		
//		Student s1 =  new Student();
//		s1.Age  = "25";
//		s1.name = "RBC";
//		s1.printInfo();
//		
		Student s1 =  new Student("rocky", 28);   // parameterized constructor
		s1.printInfo();
		
		
		
		
		
		
		
		
	}

}
