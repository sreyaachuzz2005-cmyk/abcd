package junittt;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class idloca {

	WebDriver dv;
	@Before
	public void bef()
	{
		dv=new ChromeDriver();
		dv.get("https://www.google.com");
		
	}
	@Test
	public void testjj()
	{
		dv.findElement(By.name("q")).sendKeys("apple",Keys.ENTER);
	
	}
}
