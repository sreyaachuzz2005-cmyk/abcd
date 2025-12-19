package junittt;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook_Locator {
WebDriver Sap;
@Before
public void Dot()
{
	Sap=new ChromeDriver();
	Sap.get("https://www.facebook.com/");
	
}
@Test
public void sps()
{
	Sap.findElement(By.id("email")).sendKeys("Facebook");
	Sap.findElement(By.id("pass")).sendKeys("abc123");
	Sap.findElement(By.name("login")).click();
}
}
