package test;
import org.testng.annotations.Parameters;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.beust.jcommander.Parameters;

public class day3 {

	@Parameters({"URL"})
	 @Test
	 public void login(String urlname)
	{
		System.out.println("webloginparameters");
		System.out.println(urlname);
	}
	 @BeforeSuite
		public void beforeS()
		{
			System.out.println("Suite A");
		}
	
	@Test
	public void mobilelogin()
	{
		System.out.println("mobilelogin");
	}
	@Test
	public void mobileScreenlogin()
	{
		System.out.println("mobilescreen");
	}
	@Test
	public void mobilekey()
	{
		System.out.println("mobilekb");
	}

	@Test
	public void apilogincarloan()
	{
		System.out.println("apilogin");
	}
	
	
}
