package test;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class day2 {

	 @Test
	 public void day2demo1()
	{
		System.out.println("d2demo");
	}
	 @AfterTest
		public void lastone()
		{
			System.out.println("aftertest");
		}
	
	@Test
	public void Seconddemo()
	{
		System.out.println("d2Sec-demo");
	}
	@BeforeTest
	public void xyz()
	{
		System.out.println("Bxyzdemo");
	}
	

}
