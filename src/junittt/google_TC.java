package junittt;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class google_TC {
WebDriver Abcd;
@Before
public void set()
{
	Abcd=new ChromeDriver();
	Abcd.get("https://www.google.com");
}
@Test
public void get()
{
	Abcd.getTitle();
	String actual=Abcd.getTitle();
	System.out.println(actual);
	String expected="google345";
	if (actual.equals(expected))
	{
		System.out.println("Pass");
		
	}
	else
	{
		System.out.println("Fail");
	}
		
}
@Test
public void get2()
{
	Abcd.getPageSource();
	String Store=Abcd.getPageSource();
	if(Store.contains("Gmail"))
	{
		System.out.println("Pass");
		
	}
	else
	{
		System.out.println("Fail");
	}
}
@After
public void go()
{
	//Abcd.close();
}
}
