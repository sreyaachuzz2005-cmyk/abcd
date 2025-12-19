package junittt;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class amazontc {
	WebDriver CV;
	@Before
	public void setup()
	{
		CV=new ChromeDriver();
		CV.get("https://www.amazon.in/");
	}
	@Test
	public void test()
	{
		CV.getTitle();
		String actual=CV.getTitle();
		System.out.println(actual);
		
	
String expected="amazon234";
 if (actual.equals(expected))
 {
	 System.out.println("Pass");
 }
 else
 {
	 System.out.println("Fail");
 }
}
	@After 
	public void after()
	{
		CV.close();
	}
}
