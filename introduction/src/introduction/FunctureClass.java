package introduction;

public class FunctureClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int user1age = 20;
		getAge(user1age);
		
		int user2age=15;
		getAge(user2age);
		
		int Amount= 1000;
		int time =1;
		int rate=12;
		Calulateinterestrate(Amount,time,rate);
	}
		
		
		static void getAge(int age) {
			System.out.println(age*365);
			
			
		}
		public static void Calulateinterestrate(int Amount, int time, int rate)
		{
			System.out.println((Amount*time*rate)/100);
		}

}
