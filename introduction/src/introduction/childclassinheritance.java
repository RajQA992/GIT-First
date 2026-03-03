package introduction;

public class childclassinheritance extends parentclassdemoudemy294 {
	public void engine ()
	{
		System.out.println("new engine");
	}
	public void colour ()
	{
		System.out.println(colour);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		childclassinheritance cd= new childclassinheritance();
		cd.colour();
		cd.brake();
		cd.engine();
		
	}

}
