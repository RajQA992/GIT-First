package test;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class day1 {

	@Parameters({"URL"})
	@Test
	public void demo(String urlname)
	{
		System.out.println("demo");
		System.out.println(urlname);
		
	}
	@Test
	public void demoday2()
	{
		System.out.println("demod2");
		
	}

	
	@AfterSuite
	public void day1Seconddemo()
	{
		System.out.println("after suite");
	}
}
